package com.lms.learning_management_system.dto;

import java.time.LocalDateTime;

public class QuizAttemptResponse {

    private Long attemptId;

    private Long studentId;
    private String studentName;
    private String studentUsername;
    private String studentEmail;

    private Long quizId;
    private String quizTitle;

    private Long courseId;
    private String courseName;

    private int score;
    private int totalMarks;

    private Integer instructorGrade;
    private String instructorFeedback;

    private LocalDateTime attemptDate;


    public QuizAttemptResponse(
            Long attemptId,
            Long studentId,
            String studentName,
            String studentUsername,
            String studentEmail,
            Long quizId,
            String quizTitle,
            Long courseId,
            String courseName,
            int score,
            int totalMarks,
            Integer instructorGrade,
            String instructorFeedback,
            LocalDateTime attemptDate) {

        this.attemptId = attemptId;

        this.studentId = studentId;
        this.studentName = studentName;
        this.studentUsername = studentUsername;
        this.studentEmail = studentEmail;

        this.quizId = quizId;
        this.quizTitle = quizTitle;

        this.courseId = courseId;
        this.courseName = courseName;

        this.score = score;
        this.totalMarks = totalMarks;

        this.instructorGrade = instructorGrade;
        this.instructorFeedback = instructorFeedback;

        this.attemptDate = attemptDate;
    }


    public Long getAttemptId() {
        return attemptId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentUsername() {
        return studentUsername;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public Long getQuizId() {
        return quizId;
    }

    public String getQuizTitle() {
        return quizTitle;
    }

    public Long getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getScore() {
        return score;
    }

    public int getTotalMarks() {
        return totalMarks;
    }

    public Integer getInstructorGrade() {
        return instructorGrade;
    }

    public String getInstructorFeedback() {
        return instructorFeedback;
    }

    public LocalDateTime getAttemptDate() {
        return attemptDate;
    }
}