package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.dto.QuizQuestionResponse;
import com.lms.learning_management_system.dto.QuizResultResponse;
import com.lms.learning_management_system.dto.QuizSubmissionRequest;

import java.util.List;

public interface QuizAttemptService {

    List<QuizQuestionResponse> getQuizQuestions(
            Long quizId,
            String username
    );

    QuizResultResponse submitQuiz(
            Long quizId,
            QuizSubmissionRequest request,
            String username
    );
}