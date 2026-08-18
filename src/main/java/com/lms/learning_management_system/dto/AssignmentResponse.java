package com.lms.learning_management_system.dto;

public class AssignmentResponse {

    private Long id;
    private String title;
    private String description;
    private Long courseId;
    private String courseName;

    public AssignmentResponse(
            Long id,
            String title,
            String description,
            Long courseId,
            String courseName) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.courseId = courseId;
        this.courseName = courseName;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Long getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }
}