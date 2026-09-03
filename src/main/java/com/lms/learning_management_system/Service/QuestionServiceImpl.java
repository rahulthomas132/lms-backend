package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.Question;
import com.lms.learning_management_system.Entity.Quiz;
import com.lms.learning_management_system.Repository.QuestionRepository;
import com.lms.learning_management_system.Repository.QuizRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class QuestionServiceImpl
        implements QuestionService {

    private final QuestionRepository questionRepository;
    private final QuizRepository quizRepository;

    public QuestionServiceImpl(
            QuestionRepository questionRepository,
            QuizRepository quizRepository) {

        this.questionRepository = questionRepository;
        this.quizRepository = quizRepository;
    }

    // =====================================================
    // CREATE QUESTION
    // =====================================================

    @Override
    @Transactional
    public Question createQuestion(
            Long quizId,
            Question question) {

        Quiz quiz = quizRepository
                .findById(quizId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Quiz not found with id: " + quizId
                        )
                );

        long existingQuestionCount =
                questionRepository.countByQuiz_Id(
                        quizId
                );

        if (existingQuestionCount >= 6) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "A quiz can contain a maximum of 6 questions"
            );
        }

        validateQuestion(question);

        // Database will generate a new ID
        question.setId(null);

        // Connect question to selected quiz
        question.setQuiz(quiz);

        return questionRepository.save(
                question
        );
    }


    // =====================================================
    // GET ALL QUESTIONS
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public List<Question> getAllQuestions() {

        return questionRepository.findAll();
    }


    // =====================================================
    // GET QUESTIONS BY QUIZ
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public List<Question> getQuestionsByQuizId(
            Long quizId) {

        // Confirm quiz exists
        if (!quizRepository.existsById(quizId)) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Quiz not found with id: " + quizId
            );
        }

        return questionRepository
                .findByQuiz_IdOrderByIdAsc(
                        quizId
                );
    }


    // =====================================================
    // GET QUESTION BY ID
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public Question getQuestionById(
            Long id) {

        return questionRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Question not found with id: " + id
                        )
                );
    }


    // =====================================================
    // UPDATE QUESTION
    // =====================================================

    @Override
    @Transactional
    public Question updateQuestion(
            Long id,
            Question question) {

        Question existingQuestion =
                questionRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Question not found with id: " + id
                                )
                        );

        validateQuestion(question);

        existingQuestion.setQuestionText(
                question.getQuestionText().trim()
        );

        existingQuestion.setOptionA(
                question.getOptionA().trim()
        );

        existingQuestion.setOptionB(
                question.getOptionB().trim()
        );

        existingQuestion.setOptionC(
                question.getOptionC().trim()
        );

        existingQuestion.setOptionD(
                question.getOptionD().trim()
        );

        existingQuestion.setCorrectAnswer(
                question.getCorrectAnswer()
                        .trim()
                        .toUpperCase()
        );

        /*
         * We intentionally do not change
         * the quiz relationship during update.
         */

        return questionRepository.save(
                existingQuestion
        );
    }


    // =====================================================
    // DELETE QUESTION
    // =====================================================

    @Override
    @Transactional
    public void deleteQuestion(
            Long id) {

        Question question =
                questionRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Question not found with id: " + id
                                )
                        );

        questionRepository.delete(
                question
        );
    }


    // =====================================================
    // VALIDATE QUESTION
    // =====================================================

    private void validateQuestion(
            Question question) {

        if (question == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Question details are required"
            );
        }

        if (isBlank(
                question.getQuestionText()
        )) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Question text is required"
            );
        }

        if (
                isBlank(question.getOptionA()) ||
                        isBlank(question.getOptionB()) ||
                        isBlank(question.getOptionC()) ||
                        isBlank(question.getOptionD())
        ) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "All four answer options are required"
            );
        }

        if (isBlank(
                question.getCorrectAnswer()
        )) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Correct answer is required"
            );
        }

        String correctAnswer =
                question.getCorrectAnswer()
                        .trim()
                        .toUpperCase();

        if (!correctAnswer.matches(
                "[ABCD]"
        )) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Correct answer must be A, B, C or D"
            );
        }

        question.setCorrectAnswer(
                correctAnswer
        );
    }


    // =====================================================
    // CHECK BLANK VALUE
    // =====================================================

    private boolean isBlank(
            String value) {

        return value == null ||
                value.isBlank();
    }
}