package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Service.QuizAttemptService;
import com.lms.learning_management_system.dto.QuizQuestionResponse;
import com.lms.learning_management_system.dto.QuizResultResponse;
import com.lms.learning_management_system.dto.QuizSubmissionRequest;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quiz-attempts")
public class QuizAttemptController {

    private final QuizAttemptService service;

    public QuizAttemptController(
            QuizAttemptService service) {

        this.service = service;
    }

    /*
     * Returns quiz questions without exposing
     * their correct answers.
     */
    @GetMapping("/quizzes/{quizId}/questions")
    public List<QuizQuestionResponse> getQuizQuestions(
            @PathVariable Long quizId,
            Authentication authentication) {

        return service.getQuizQuestions(
                quizId,
                authentication.getName()
        );
    }

    /*
     * Sends the student's answers to Spring Boot.
     * The backend calculates and saves the score.
     */
    @PostMapping("/quizzes/{quizId}/submit")
    public QuizResultResponse submitQuiz(
            @PathVariable Long quizId,
            @RequestBody QuizSubmissionRequest request,
            Authentication authentication) {

        return service.submitQuiz(
                quizId,
                request,
                authentication.getName()
        );
    }
}