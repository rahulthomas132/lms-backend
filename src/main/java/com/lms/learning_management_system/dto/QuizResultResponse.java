package com.lms.learning_management_system.dto;

import java.time.LocalDateTime;

public class QuizResultResponse {

    private Long attemptId;
    private Long quizId;
    private String quizTitle;
    private int correctAnswers;
    private int totalQuestions;
    private int score;
    private int totalMarks;
    private int percentage;
    private LocalDateTime attemptDate;

    public QuizResultResponse(
            Long attemptId,
            Long quizId,
            String quizTitle,
            int correctAnswers,
            int totalQuestions,
            int score,
            int totalMarks,
            int percentage,
            LocalDateTime attemptDate) {

        this.attemptId = attemptId;
        this.quizId = quizId;
        this.quizTitle = quizTitle;
        this.correctAnswers = correctAnswers;
        this.totalQuestions = totalQuestions;
        this.score = score;
        this.totalMarks = totalMarks;
        this.percentage = percentage;
        this.attemptDate = attemptDate;
    }

    public Long getAttemptId() {
        return attemptId;
    }

    public Long getQuizId() {
        return quizId;
    }

    public String getQuizTitle() {
        return quizTitle;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public int getScore() {
        return score;
    }

    public int getTotalMarks() {
        return totalMarks;
    }

    public int getPercentage() {
        return percentage;
    }

    public LocalDateTime getAttemptDate() {
        return attemptDate;
    }
}