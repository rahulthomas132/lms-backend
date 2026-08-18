package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.Quiz;

import java.util.List;

public interface QuizService {

    Quiz createQuiz(Quiz quiz);

    List<Quiz> getAllQuizzes();

    Quiz getQuizById(Long id);

    Quiz updateQuiz(Long id, Quiz quiz);

    void deleteQuiz(Long id);
}