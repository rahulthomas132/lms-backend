package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Entity.Quiz;
import com.lms.learning_management_system.Service.QuizService;
import com.lms.learning_management_system.dto.QuizResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController {

    private final QuizService service;

    public QuizController(QuizService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<QuizResponse> createQuiz(
            @RequestBody Quiz quiz) {

        Quiz savedQuiz = service.createQuiz(quiz);

        return new ResponseEntity<>(
                convertToResponse(savedQuiz),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<List<QuizResponse>> getAllQuizzes() {

        List<QuizResponse> quizzes =
                service.getAllQuizzes()
                        .stream()
                        .map(this::convertToResponse)
                        .toList();

        return ResponseEntity.ok(quizzes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuizResponse> getQuizById(
            @PathVariable Long id) {

        Quiz quiz = service.getQuizById(id);

        return ResponseEntity.ok(
                convertToResponse(quiz)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuizResponse> updateQuiz(
            @PathVariable Long id,
            @RequestBody Quiz quiz) {

        Quiz updatedQuiz =
                service.updateQuiz(id, quiz);

        return ResponseEntity.ok(
                convertToResponse(updatedQuiz)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteQuiz(
            @PathVariable Long id) {

        service.deleteQuiz(id);

        return ResponseEntity.ok(
                "Quiz deleted successfully"
        );
    }

    private QuizResponse convertToResponse(Quiz quiz) {

        Long courseId = null;
        String courseName = null;

        if (quiz.getCourse() != null) {
            courseId = quiz.getCourse().getId();
            courseName =
                    quiz.getCourse().getCourseName();
        }

        int questionCount =
                quiz.getQuestions() == null
                        ? 0
                        : quiz.getQuestions().size();

        return new QuizResponse(
                quiz.getId(),
                quiz.getTitle(),
                quiz.getDescription(),
                quiz.getTotalMarks(),
                questionCount,
                courseId,
                courseName
        );
    }
}