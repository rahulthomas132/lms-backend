package com.lms.learning_management_system.dto;

public class DashboardCourseResponse {

    private Long id;
    private String courseName;
    private String description;
    private int progressPercentage;

    public DashboardCourseResponse(
            Long id,
            String courseName,
            String description,
            int progressPercentage) {

        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.progressPercentage = progressPercentage;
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

    public int getProgressPercentage() {
        return progressPercentage;
    }
}