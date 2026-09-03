package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.Question;

import java.util.List;

public interface QuestionService {

    Question createQuestion(
            Long quizId,
            Question question
    );

    List<Question> getAllQuestions();

    List<Question> getQuestionsByQuizId(Long quizId);

    Question getQuestionById(Long id);

    Question updateQuestion(
            Long id,
            Question question
    );

    void deleteQuestion(Long id);
}