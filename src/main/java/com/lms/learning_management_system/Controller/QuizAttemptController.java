package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Service.QuizAttemptService;
import com.lms.learning_management_system.dto.QuizAttemptResponse;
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

// =====================================================
// STUDENT - VIEW OWN QUIZ ATTEMPTS
// =====================================================

    @GetMapping("/me")
    public List<QuizAttemptResponse> getMyAttempts(
            Authentication authentication) {

        return service.getMyAttempts(
                authentication.getName()
        );
    }
    // =====================================================
    // STUDENT - GET QUIZ QUESTIONS
    // =====================================================

    @GetMapping("/quizzes/{quizId}/questions")
    public List<QuizQuestionResponse> getQuizQuestions(
            @PathVariable Long quizId,
            Authentication authentication) {

        return service.getQuizQuestions(
                quizId,
                authentication.getName()
        );
    }


    // =====================================================
    // STUDENT - SUBMIT QUIZ
    // =====================================================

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


    // =====================================================
    // INSTRUCTOR - VIEW ATTEMPTS FOR ONE QUIZ
    // =====================================================

    @GetMapping("/instructor/quizzes/{quizId}")
    public List<QuizAttemptResponse> getAttemptsByQuiz(
            @PathVariable Long quizId) {

        return service.getAttemptsByQuiz(
                quizId
        );
    }


    // =====================================================
    // INSTRUCTOR - GRADE QUIZ ATTEMPT
    // =====================================================

    @PutMapping("/instructor/{attemptId}/grade")
    public QuizAttemptResponse gradeAttempt(
            @PathVariable Long attemptId,
            @RequestParam Integer instructorGrade,
            @RequestParam(required = false)
            String instructorFeedback) {

        return service.gradeAttempt(
                attemptId,
                instructorGrade,
                instructorFeedback
        );
    }


    // =====================================================
    // ADMIN - VIEW ALL QUIZ ATTEMPTS
    // =====================================================

    @GetMapping("/admin/all")
    public List<QuizAttemptResponse> getAllAttempts() {

        return service.getAllAttempts();
    }


}