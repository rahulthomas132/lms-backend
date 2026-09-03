package com.lms.learning_management_system.dto;

import java.util.List;

public class AdminInstructorResponse {

    private Long id;
    private String fullName;
    private String username;
    private String email;
    private String role;
    private int assignedCourseCount;
    private List<String> assignedCourses;

    public AdminInstructorResponse(
            Long id,
            String fullName,
            String username,
            String email,
            String role,
            int assignedCourseCount,
            List<String> assignedCourses) {

        this.id = id;
        this.fullName = fullName;
        this.username = username;
        this.email = email;
        this.role = role;
        this.assignedCourseCount = assignedCourseCount;
        this.assignedCourses = assignedCourses;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public int getAssignedCourseCount() {
        return assignedCourseCount;
    }

    public List<String> getAssignedCourses() {
        return assignedCourses;
    }
}