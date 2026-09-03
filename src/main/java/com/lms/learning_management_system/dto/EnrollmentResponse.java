package com.lms.learning_management_system.dto;

public class EnrollmentResponse {

    private Long id;

    private Long studentId;
    private String studentName;
    private String username;

    private Long courseId;
    private String courseName;
    private String courseDescription;

    private int progressPercentage;

    public EnrollmentResponse(
            Long id,
            Long studentId,
            String studentName,
            String username,
            Long courseId,
            String courseName,
            String courseDescription,
            int progressPercentage) {

        this.id = id;
        this.studentId = studentId;
        this.studentName = studentName;
        this.username = username;
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseDescription = courseDescription;
        this.progressPercentage = progressPercentage;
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

    public String getUsername() {
        return username;
    }

    public Long getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getCourseDescription() {
        return courseDescription;
    }

    public int getProgressPercentage() {
        return progressPercentage;
    }
}