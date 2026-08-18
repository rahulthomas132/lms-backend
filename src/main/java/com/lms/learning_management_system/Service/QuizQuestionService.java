package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.QuizQuestion;

import java.util.List;

public interface QuizQuestionService {

    // Create Question
    QuizQuestion createQuestion(QuizQuestion question);


    // Get All Questions
    List<QuizQuestion> getAllQuestions();


    // Get Question By ID
    QuizQuestion getQuestionById(Long id);


    // Update Question
    QuizQuestion updateQuestion(Long id, QuizQuestion question);


    // Delete Question
    void deleteQuestion(Long id);
}