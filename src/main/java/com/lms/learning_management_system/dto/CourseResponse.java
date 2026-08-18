package com.lms.learning_management_system.dto;

public class CourseResponse {

    private Long id;
    private String courseName;
    private String description;
    private String instructorName;

    public CourseResponse(
            Long id,
            String courseName,
            String description,
            String instructorName) {

        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.instructorName = instructorName;
    }

    public Long getId() {
        return id;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getDescription() {
        return description;
    }

    public String getInstructorName() {
        return instructorName;
    }
}