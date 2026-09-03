package com.lms.learning_management_system.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "assignment_submissions")
public class AssignmentSubmission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    // =====================================================
    // STUDENT
    // =====================================================

    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;


    // =====================================================
    // ASSIGNMENT
    // =====================================================

    @ManyToOne
    @JoinColumn(name = "assignment_id")
    private Assignment assignment;


    // =====================================================
    // STUDENT SUBMISSION
    // =====================================================

    @Column(length = 3000)
    private String submissionText;


    private LocalDateTime submittedAt;


    // =====================================================
    // INSTRUCTOR GRADING
    // =====================================================

    private Integer score;


    @Column(length = 2000)
    private String feedback;


    private String status;


    // =====================================================
    // DEFAULT CONSTRUCTOR
    // =====================================================

    public AssignmentSubmission() {
    }


    // =====================================================
    // GETTERS AND SETTERS
    // =====================================================

    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public User getStudent() {
        return student;
    }


    public void setStudent(User student) {
        this.student = student;
    }


    public Assignment getAssignment() {
        return assignment;
    }


    public void setAssignment(Assignment assignment) {
        this.assignment = assignment;
    }


    public String getSubmissionText() {
        return submissionText;
    }


    public void setSubmissionText(String submissionText) {
        this.submissionText = submissionText;
    }


    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }


    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }


    public Integer getScore() {
        return score;
    }


    public void setScore(Integer score) {
        this.score = score;
    }


    public String getFeedback() {
        return feedback;
    }


    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }


    public String getStatus() {
        return status;
    }


    public void setStatus(String status) {
        this.status = status;
    }
}