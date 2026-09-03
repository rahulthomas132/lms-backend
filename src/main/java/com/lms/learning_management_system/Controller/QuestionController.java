package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Entity.Question;
import com.lms.learning_management_system.Service.QuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(
            QuestionService questionService) {

        this.questionService =
                questionService;
    }


    // =====================================================
    // CREATE QUESTION FOR QUIZ
    // =====================================================

    @PostMapping("/quiz/{quizId}")
    public ResponseEntity<Question>
    createQuestion(
            @PathVariable Long quizId,
            @RequestBody Question question) {

        Question createdQuestion =
                questionService
                        .createQuestion(
                                quizId,
                                question
                        );

        return ResponseEntity.ok(
                createdQuestion
        );
    }


    // =====================================================
    // GET ALL QUESTIONS
    // =====================================================

    @GetMapping
    public ResponseEntity<List<Question>>
    getAllQuestions() {

        return ResponseEntity.ok(
                questionService
                        .getAllQuestions()
        );
    }


    // =====================================================
    // GET QUESTIONS BY QUIZ
    // =====================================================

    @GetMapping("/quiz/{quizId}")
    public ResponseEntity<List<Question>>
    getQuestionsByQuizId(
            @PathVariable Long quizId) {

        return ResponseEntity.ok(
                questionService
                        .getQuestionsByQuizId(
                                quizId
                        )
        );
    }


    // =====================================================
    // GET QUESTION BY ID
    // =====================================================

    @GetMapping("/{id}")
    public ResponseEntity<Question>
    getQuestionById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                questionService
                        .getQuestionById(
                                id
                        )
        );
    }


    // =====================================================
    // UPDATE QUESTION
    // =====================================================

    @PutMapping("/{id}")
    public ResponseEntity<Question>
    updateQuestion(
            @PathVariable Long id,
            @RequestBody Question question) {

        Question updatedQuestion =
                questionService
                        .updateQuestion(
                                id,
                                question
                        );

        return ResponseEntity.ok(
                updatedQuestion
        );
    }


    // =====================================================
    // DELETE QUESTION
    // =====================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<String>
    deleteQuestion(
            @PathVariable Long id) {

        questionService
                .deleteQuestion(id);

        return ResponseEntity.ok(
                "Question deleted successfully"
        );
    }
}