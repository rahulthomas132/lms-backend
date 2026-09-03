package com.lms.learning_management_system.dto;

public class InstructorCourseResponse {

    private Long courseId;
    private String courseName;
    private String description;

    public InstructorCourseResponse(
            Long courseId,
            String courseName,
            String description) {

        this.courseId = courseId;
        this.courseName = courseName;
        this.description = description;
    }

    public Long getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getDescription() {
        return description;
    }
}