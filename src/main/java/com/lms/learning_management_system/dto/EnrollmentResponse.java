package com.lms.learning_management_system.dto;

public class EnrollmentResponse {

    private Long id;
    private Long courseId;
    private String courseName;
    private String courseDescription;

    public EnrollmentResponse(
            Long id,
            Long courseId,
            String courseName,
            String courseDescription) {

        this.id = id;
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseDescription = courseDescription;
    }

    public Long getId() {
        return id;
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
}