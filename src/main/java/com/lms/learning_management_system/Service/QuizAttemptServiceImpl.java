package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.Question;
import com.lms.learning_management_system.Entity.Quiz;
import com.lms.learning_management_system.Entity.QuizAttempt;
import com.lms.learning_management_system.Entity.User;
import com.lms.learning_management_system.Repository.EnrollmentRepository;
import com.lms.learning_management_system.Repository.QuestionRepository;
import com.lms.learning_management_system.Repository.QuizAttemptRepository;
import com.lms.learning_management_system.Repository.QuizRepository;
import com.lms.learning_management_system.Repository.UserRepository;
import com.lms.learning_management_system.dto.QuizAnswerRequest;
import com.lms.learning_management_system.dto.QuizQuestionResponse;
import com.lms.learning_management_system.dto.QuizResultResponse;
import com.lms.learning_management_system.dto.QuizSubmissionRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class QuizAttemptServiceImpl
        implements QuizAttemptService {

    private final QuizAttemptRepository attemptRepository;
    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;
    private final EnrollmentRepository enrollmentRepository;

    public QuizAttemptServiceImpl(
            QuizAttemptRepository attemptRepository,
            QuizRepository quizRepository,
            QuestionRepository questionRepository,
            UserRepository userRepository,
            EnrollmentRepository enrollmentRepository) {

        this.attemptRepository = attemptRepository;
        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.userRepository = userRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    /*
     * Returns quiz questions without exposing
     * the correct answers to React.
     */
    @Override
    @Transactional(readOnly = true)
    public List<QuizQuestionResponse> getQuizQuestions(
            Long quizId,
            String username) {

        User student = getCurrentUser(username);

        Quiz quiz = getAuthorizedQuiz(
                quizId,
                student
        );

        List<Question> questions =
                questionRepository
                        .findByQuiz_IdOrderByIdAsc(
                                quiz.getId()
                        );

        return questions.stream()
                .map(question ->
                        new QuizQuestionResponse(
                                question.getId(),
                                question.getQuestionText(),
                                question.getOptionA(),
                                question.getOptionB(),
                                question.getOptionC(),
                                question.getOptionD()
                        )
                )
                .toList();
    }

    /*
     * Checks the submitted answers on the server,
     * calculates the result and stores the attempt.
     */
    @Override
    @Transactional
    public QuizResultResponse submitQuiz(
            Long quizId,
            QuizSubmissionRequest request,
            String username) {

        User student = getCurrentUser(username);

        Quiz quiz = getAuthorizedQuiz(
                quizId,
                student
        );

        List<Question> questions =
                questionRepository
                        .findByQuiz_IdOrderByIdAsc(
                                quiz.getId()
                        );

        if (questions.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "This quiz does not contain any questions"
            );
        }

        List<QuizAnswerRequest> submittedAnswers;

        if (request == null ||
                request.getAnswers() == null) {

            submittedAnswers =
                    Collections.emptyList();
        } else {
            submittedAnswers =
                    request.getAnswers();
        }

        Map<Long, QuizAnswerRequest> answerMap =
                submittedAnswers.stream()
                        .filter(answer ->
                                answer != null &&
                                        answer.getQuestionId() != null)
                        .collect(
                                Collectors.toMap(
                                        QuizAnswerRequest
                                                ::getQuestionId,
                                        Function.identity(),
                                        (firstAnswer,
                                         latestAnswer) ->
                                                latestAnswer
                                )
                        );

        int correctAnswers = 0;

        for (Question question : questions) {

            QuizAnswerRequest submittedAnswer =
                    answerMap.get(question.getId());

            if (submittedAnswer != null &&
                    isCorrectAnswer(
                            question,
                            submittedAnswer
                                    .getSelectedAnswer()
                    )) {

                correctAnswers++;
            }
        }

        int totalQuestions = questions.size();

        int totalMarks = quiz.getTotalMarks() > 0
                ? quiz.getTotalMarks()
                : totalQuestions;

        int score = (int) Math.round(
                correctAnswers *
                        totalMarks /
                        (double) totalQuestions
        );

        int percentage = (int) Math.round(
                correctAnswers *
                        100.0 /
                        totalQuestions
        );

        LocalDateTime attemptDate =
                LocalDateTime.now();

        QuizAttempt attempt =
                new QuizAttempt();

        attempt.setStudent(student);
        attempt.setQuiz(quiz);
        attempt.setScore(score);
        attempt.setAttemptDate(attemptDate);

        QuizAttempt savedAttempt =
                attemptRepository.save(attempt);

        return new QuizResultResponse(
                savedAttempt.getId(),
                quiz.getId(),
                quiz.getTitle(),
                correctAnswers,
                totalQuestions,
                score,
                totalMarks,
                percentage,
                savedAttempt.getAttemptDate()
        );
    }

    /*
     * Finds the user represented by the JWT.
     */
    private User getCurrentUser(
            String username) {

        return userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Logged-in user was not found"
                        )
                );
    }

    /*
     * Finds the quiz and verifies that the student
     * is enrolled in its course.
     */
    private Quiz getAuthorizedQuiz(
            Long quizId,
            User student) {

        Quiz quiz = quizRepository
                .findById(quizId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Quiz was not found"
                        )
                );

        if (quiz.getCourse() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "This quiz is not connected to a course"
            );
        }

        Long courseId =
                quiz.getCourse().getId();

        enrollmentRepository
                .findFirstByStudent_IdAndCourse_IdOrderByIdDesc(
                        student.getId(),
                        courseId
                )
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.FORBIDDEN,
                                "You must enroll in this course before taking its quiz"
                        )
                );

        return quiz;
    }

    /*
     * Supports correct answers stored as:
     * A, B, C, D, OPTION_A, OPTION_B,
     * or the complete option text.
     */
    private boolean isCorrectAnswer(
            Question question,
            String selectedAnswer) {

        if (selectedAnswer == null ||
                selectedAnswer.isBlank() ||
                question.getCorrectAnswer() == null ||
                question.getCorrectAnswer().isBlank()) {

            return false;
        }

        String selectedCode =
                normalizeAnswerCode(
                        selectedAnswer
                );

        String correctCode =
                normalizeAnswerCode(
                        question.getCorrectAnswer()
                );

        boolean selectedIsOptionCode =
                selectedCode.matches("[ABCD]");

        boolean correctIsOptionCode =
                correctCode.matches("[ABCD]");

        if (selectedIsOptionCode &&
                correctIsOptionCode) {

            return selectedCode.equals(correctCode);
        }

        String selectedOptionText =
                getOptionText(
                        question,
                        selectedCode
                );

        return selectedOptionText != null &&
                selectedOptionText
                        .trim()
                        .equalsIgnoreCase(
                                question
                                        .getCorrectAnswer()
                                        .trim()
                        );
    }

    /*
     * Converts A, optionA, OPTION_A and similar
     * formats into a single letter.
     */
    private String normalizeAnswerCode(
            String answer) {

        String normalized = answer
                .trim()
                .toUpperCase()
                .replace("_", "")
                .replace("-", "")
                .replace(" ", "");

        return switch (normalized) {
            case "A", "OPTIONA" -> "A";
            case "B", "OPTIONB" -> "B";
            case "C", "OPTIONC" -> "C";
            case "D", "OPTIOND" -> "D";
            default -> normalized;
        };
    }

    /*
     * Returns the text belonging to the
     * selected option letter.
     */
    private String getOptionText(
            Question question,
            String optionCode) {

        return switch (optionCode) {
            case "A" -> question.getOptionA();
            case "B" -> question.getOptionB();
            case "C" -> question.getOptionC();
            case "D" -> question.getOptionD();
            default -> null;
        };
    }
}