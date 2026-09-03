package com.lms.learning_management_system.dto;

import java.time.LocalDateTime;

public class AdminQuizAttemptResponse {

    private Long id;

    private Long studentId;
    private String studentName;
    private String username;

    private Long quizId;
    private String quizTitle;

    private Long courseId;
    private String courseName;

    private int score;

    private LocalDateTime attemptDate;


    public AdminQuizAttemptResponse() {
    }


    public AdminQuizAttemptResponse(
            Long id,
            Long studentId,
            String studentName,
            String username,
            Long quizId,
            String quizTitle,
            Long courseId,
            String courseName,
            int score,
            LocalDateTime attemptDate
    ) {
        this.id = id;
        this.studentId = studentId;
        this.studentName = studentName;
        this.username = username;
        this.quizId = quizId;
        this.quizTitle = quizTitle;
        this.courseId = courseId;
        this.courseName = courseName;
        this.score = score;
        this.attemptDate = attemptDate;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }


    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }


    public Long getQuizId() {
        return quizId;
    }

    public void setQuizId(Long quizId) {
        this.quizId = quizId;
    }


    public String getQuizTitle() {
        return quizTitle;
    }

    public void setQuizTitle(String quizTitle) {
        this.quizTitle = quizTitle;
    }


    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }


    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }


    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }


    public LocalDateTime getAttemptDate() {
        return attemptDate;
    }

    public void setAttemptDate(LocalDateTime attemptDate) {
        this.attemptDate = attemptDate;
    }
}