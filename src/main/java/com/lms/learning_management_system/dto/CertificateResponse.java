package com.lms.learning_management_system.dto;

public class CertificateResponse {

    private Long id;
    private String studentName;
    private String courseName;
    private String certificateNumber;
    private String issueDate;

    public CertificateResponse(
            Long id,
            String studentName,
            String courseName,
            String certificateNumber,
            String issueDate) {

        this.id = id;
        this.studentName = studentName;
        this.courseName = courseName;
        this.certificateNumber = certificateNumber;
        this.issueDate = issueDate;
    }

    public Long getId() {
        return id;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getCertificateNumber() {
        return certificateNumber;
    }

    public String getIssueDate() {
        return issueDate;
    }
}