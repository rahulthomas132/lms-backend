package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Entity.QuizQuestion;
import com.lms.learning_management_system.Service.QuizQuestionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/quiz-questions")
public class QuizQuestionController {


    private final QuizQuestionService service;


    public QuizQuestionController(QuizQuestionService service) {
        this.service = service;
    }


    // Create Question
    @PostMapping
    public ResponseEntity<QuizQuestion> createQuestion(
            @RequestBody QuizQuestion question) {

        QuizQuestion savedQuestion = service.createQuestion(question);

        return new ResponseEntity<>(savedQuestion, HttpStatus.CREATED);
    }


    // Get All Questions
    @GetMapping
    public ResponseEntity<List<QuizQuestion>> getAllQuestions() {

        return ResponseEntity.ok(service.getAllQuestions());
    }


    // Get Question By ID
    @GetMapping("/{id}")
    public ResponseEntity<QuizQuestion> getQuestionById(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.getQuestionById(id));
    }


    // Update Question
    @PutMapping("/{id}")
    public ResponseEntity<QuizQuestion> updateQuestion(
            @PathVariable Long id,
            @RequestBody QuizQuestion question) {

        return ResponseEntity.ok(service.updateQuestion(id, question));
    }


    // Delete Question
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteQuestion(
            @PathVariable Long id) {

        service.deleteQuestion(id);

        return ResponseEntity.ok("Question deleted successfully");
    }
}