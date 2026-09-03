package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.QuizAttempt;
import com.lms.learning_management_system.dto.QuizQuestionResponse;
import com.lms.learning_management_system.dto.QuizResultResponse;
import com.lms.learning_management_system.dto.QuizSubmissionRequest;
import com.lms.learning_management_system.dto.QuizAttemptResponse;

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

    List<QuizAttemptResponse> getAttemptsByQuiz(Long quizId);

    QuizAttemptResponse gradeAttempt(
            Long attemptId,
            Integer instructorGrade,
            String instructorFeedback
    );

    List<QuizAttemptResponse> getAllAttempts();

    List<QuizAttemptResponse> getMyAttempts(
            String username
    );
}