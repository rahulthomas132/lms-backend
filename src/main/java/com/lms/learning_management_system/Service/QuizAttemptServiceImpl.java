package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.Question;
import com.lms.learning_management_system.Entity.Quiz;
import com.lms.learning_management_system.Entity.QuizAnswer;
import com.lms.learning_management_system.Entity.QuizAttempt;
import com.lms.learning_management_system.Entity.User;

import com.lms.learning_management_system.Repository.EnrollmentRepository;
import com.lms.learning_management_system.Repository.QuestionRepository;
import com.lms.learning_management_system.Repository.QuizAnswerRepository;
import com.lms.learning_management_system.Repository.QuizAttemptRepository;
import com.lms.learning_management_system.Repository.QuizRepository;
import com.lms.learning_management_system.Repository.UserRepository;

import com.lms.learning_management_system.dto.QuizAnswerRequest;
import com.lms.learning_management_system.dto.QuizQuestionResponse;
import com.lms.learning_management_system.dto.QuizResultResponse;
import com.lms.learning_management_system.dto.QuizSubmissionRequest;

import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.lms.learning_management_system.dto.QuizAttemptResponse;

import java.time.LocalDateTime;
import java.util.ArrayList;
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

    // NEW
    private final QuizAnswerRepository quizAnswerRepository;


    public QuizAttemptServiceImpl(
            QuizAttemptRepository attemptRepository,
            QuizRepository quizRepository,
            QuestionRepository questionRepository,
            UserRepository userRepository,
            EnrollmentRepository enrollmentRepository,
            QuizAnswerRepository quizAnswerRepository) {

        this.attemptRepository = attemptRepository;
        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.userRepository = userRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.quizAnswerRepository = quizAnswerRepository;
    }


    // =====================================================
    // STUDENT - GET QUIZ QUESTIONS
    // =====================================================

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

        if (questions.size() < 5) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "This quiz is not ready yet. Minimum 5 questions are required."
            );
        }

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


    // =====================================================
    // STUDENT - SUBMIT QUIZ
    // =====================================================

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


        // -----------------------------------------
        // Get submitted answers
        // -----------------------------------------

        List<QuizAnswerRequest> submittedAnswers;

        if (request == null ||
                request.getAnswers() == null) {

            submittedAnswers =
                    Collections.emptyList();

        } else {

            submittedAnswers =
                    request.getAnswers();
        }


        // -----------------------------------------
        // Convert answers to Map
        //
        // questionId -> selected answer
        // -----------------------------------------

        Map<Long, QuizAnswerRequest> answerMap =
                submittedAnswers.stream()
                        .filter(answer ->
                                answer != null &&
                                        answer.getQuestionId() != null)
                        .collect(
                                Collectors.toMap(
                                        QuizAnswerRequest::getQuestionId,
                                        Function.identity(),
                                        (firstAnswer, latestAnswer) ->
                                                latestAnswer
                                )
                        );


        // -----------------------------------------
        // Calculate correct answers
        // -----------------------------------------

        int correctAnswers = 0;

        for (Question question : questions) {

            QuizAnswerRequest submittedAnswer =
                    answerMap.get(
                            question.getId()
                    );

            if (submittedAnswer != null &&
                    isCorrectAnswer(
                            question,
                            submittedAnswer.getSelectedAnswer()
                    )) {

                correctAnswers++;
            }
        }


        int totalQuestions =
                questions.size();


        int totalMarks =
                quiz.getTotalMarks() > 0
                        ? quiz.getTotalMarks()
                        : totalQuestions;


        int score =
                (int) Math.round(
                        correctAnswers *
                                totalMarks /
                                (double) totalQuestions
                );


        int percentage =
                (int) Math.round(
                        correctAnswers *
                                100.0 /
                                totalQuestions
                );


        // -----------------------------------------
        // Create QuizAttempt
        // -----------------------------------------

        QuizAttempt attempt =
                new QuizAttempt();

        attempt.setStudent(student);

        attempt.setQuiz(quiz);

        attempt.setScore(score);

        attempt.setAttemptDate(
                LocalDateTime.now()
        );


        QuizAttempt savedAttempt =
                attemptRepository.save(
                        attempt
                );


        // =================================================
        // NEW - SAVE EVERY QUESTION ANSWER
        // =================================================

        List<QuizAnswer> answersToSave =
                new ArrayList<>();


        for (Question question : questions) {
            QuizAnswerRequest submittedAnswer =
                    answerMap.get(
                            question.getId()
                    );


            QuizAnswer quizAnswer = getQuizAnswer(question, savedAttempt, submittedAnswer);


            answersToSave.add(
                    quizAnswer
            );
        }


        quizAnswerRepository.saveAll(
                answersToSave
        );


        // -----------------------------------------
        // Return result to student
        // -----------------------------------------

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

    private static @NonNull QuizAnswer getQuizAnswer(Question question, QuizAttempt savedAttempt, QuizAnswerRequest submittedAnswer) {
        QuizAnswer quizAnswer =
                new QuizAnswer();


        quizAnswer.setQuizAttempt(
                savedAttempt
        );


        quizAnswer.setQuestion(
                question
        );


        // Student may leave question unanswered
        if (submittedAnswer == null) {

            quizAnswer.setSelectedAnswer(
                    null
            );

        } else {

            String selectedAnswer =
                    submittedAnswer
                            .getSelectedAnswer();

            if (selectedAnswer == null ||
                    selectedAnswer.isBlank()) {

                quizAnswer.setSelectedAnswer(
                        null
                );

            } else {

                quizAnswer.setSelectedAnswer(
                        selectedAnswer
                );
            }
        }
        return quizAnswer;
    }


    // =====================================================
    // INSTRUCTOR - VIEW ATTEMPTS FOR ONE QUIZ
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public List<QuizAttemptResponse> getAttemptsByQuiz(
            Long quizId) {

        Quiz quiz =
                quizRepository
                        .findById(quizId)
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Quiz was not found"
                                )
                        );

        return attemptRepository
                .findByQuiz_Id(
                        quiz.getId()
                )
                .stream()
                .map(this::convertToAttemptResponse)
                .toList();
    }


    // =====================================================
    // INSTRUCTOR - GRADE ATTEMPT
    // =====================================================

    @Override
    @Transactional
    public QuizAttemptResponse gradeAttempt(
            Long attemptId,
            Integer instructorGrade,
            String instructorFeedback) {


        QuizAttempt attempt =
                attemptRepository
                        .findById(attemptId)
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Quiz attempt was not found"
                                )
                        );


        if (instructorGrade == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Instructor grade is required"
            );
        }


        Quiz quiz =
                attempt.getQuiz();


        int maximumMarks =
                quiz.getTotalMarks();


        if (instructorGrade < 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Instructor grade cannot be negative"
            );
        }


        if (maximumMarks > 0 &&
                instructorGrade > maximumMarks) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Instructor grade cannot exceed quiz total marks"
            );
        }


        attempt.setInstructorGrade(
                instructorGrade
        );


        attempt.setInstructorFeedback(
                instructorFeedback
        );


        QuizAttempt savedAttempt =
                attemptRepository.save(
                        attempt
                );

        return convertToAttemptResponse(
                savedAttempt
        );

    }

// =====================================================
// STUDENT - VIEW OWN QUIZ ATTEMPTS
// =====================================================

    @Override
    @Transactional(readOnly = true)
    public List<QuizAttemptResponse> getMyAttempts(
            String username) {

        User student =
                getCurrentUser(username);

        return attemptRepository
                .findByStudentId(
                        student.getId()
                )
                .stream()
                .map(this::convertToAttemptResponse)
                .toList();
    }
    // =====================================================
    // ADMIN - VIEW ALL QUIZ ATTEMPTS
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public List<QuizAttemptResponse> getAllAttempts() {

        return attemptRepository
                .findAllByOrderByAttemptDateDesc()
                .stream()
                .map(this::convertToAttemptResponse)
                .toList();
    }


    // =====================================================
    // FIND LOGGED-IN STUDENT
    // =====================================================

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


    // =====================================================
    // VERIFY STUDENT CAN ACCESS QUIZ
    // =====================================================

    private Quiz getAuthorizedQuiz(
            Long quizId,
            User student) {

        Quiz quiz =
                quizRepository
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
                quiz.getCourse()
                        .getId();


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


    // =====================================================
    // CHECK ANSWER
    // =====================================================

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
                selectedCode.matches(
                        "[ABCD]"
                );


        boolean correctIsOptionCode =
                correctCode.matches(
                        "[ABCD]"
                );


        if (selectedIsOptionCode &&
                correctIsOptionCode) {

            return selectedCode.equals(
                    correctCode
            );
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


    // =====================================================
    // NORMALIZE ANSWER FORMAT
    // =====================================================

    private String normalizeAnswerCode(
            String answer) {

        String normalized =
                answer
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


    // =====================================================
    // GET OPTION TEXT
    // =====================================================

    private String getOptionText(
            Question question,
            String optionCode) {

        return switch (optionCode) {

            case "A" ->
                    question.getOptionA();

            case "B" ->
                    question.getOptionB();

            case "C" ->
                    question.getOptionC();

            case "D" ->
                    question.getOptionD();

            default ->
                    null;
        };
    }

    private QuizAttemptResponse convertToAttemptResponse(
            QuizAttempt attempt) {

        User student =
                attempt.getStudent();

        Quiz quiz =
                attempt.getQuiz();

        Long courseId = null;
        String courseName = null;

        if (quiz != null &&
                quiz.getCourse() != null) {

            courseId =
                    quiz.getCourse().getId();

            courseName =
                    quiz.getCourse()
                            .getCourseName();
        }

        return new QuizAttemptResponse(

                attempt.getId(),

                student != null
                        ? student.getId()
                        : null,

                student != null
                        ? student.getFullName()
                        : null,

                student != null
                        ? student.getUsername()
                        : null,

                student != null
                        ? student.getEmail()
                        : null,

                quiz != null
                        ? quiz.getId()
                        : null,

                quiz != null
                        ? quiz.getTitle()
                        : null,

                courseId,

                courseName,

                attempt.getScore(),

                quiz != null
                        ? quiz.getTotalMarks()
                        : 0,

                attempt.getInstructorGrade(),

                attempt.getInstructorFeedback(),

                attempt.getAttemptDate()
        );
    }
}