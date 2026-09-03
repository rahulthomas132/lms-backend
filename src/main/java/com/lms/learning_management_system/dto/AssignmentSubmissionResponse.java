package com.lms.learning_management_system.dto;

import java.time.LocalDateTime;

public class AssignmentSubmissionResponse {

    private Long id;

    private Long studentId;
    private String studentName;
    private String studentUsername;
    private String studentEmail;

    private Long assignmentId;
    private String assignmentTitle;

    private Long courseId;
    private String courseName;

    private String submissionText;
    private String status;

    private LocalDateTime submittedAt;

    private Integer score;
    private String feedback;


    public AssignmentSubmissionResponse(
            Long id,
            Long studentId,
            String studentName,
            String studentUsername,
            String studentEmail,
            Long assignmentId,
            String assignmentTitle,
            Long courseId,
            String courseName,
            String submissionText,
            String status,
            LocalDateTime submittedAt,
            Integer score,
            String feedback) {

        this.id = id;

        this.studentId = studentId;
        this.studentName = studentName;
        this.studentUsername = studentUsername;
        this.studentEmail = studentEmail;

        this.assignmentId = assignmentId;
        this.assignmentTitle = assignmentTitle;

        this.courseId = courseId;
        this.courseName = courseName;

        this.submissionText = submissionText;
        this.status = status;
        this.submittedAt = submittedAt;

        this.score = score;
        this.feedback = feedback;
    }


    public Long getId() {
        return id;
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


    public Long getAssignmentId() {
        return assignmentId;
    }


    public String getAssignmentTitle() {
        return assignmentTitle;
    }


    public Long getCourseId() {
        return courseId;
    }


    public String getCourseName() {
        return courseName;
    }


    public String getSubmissionText() {
        return submissionText;
    }


    public String getStatus() {
        return status;
    }


    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }


    public Integer getScore() {
        return score;
    }


    public String getFeedback() {
        return feedback;
    }
}