package com.lms.learning_management_system.dto;

import java.util.List;

public class InstructorDashboardResponse {

    private Long instructorId;
    private String fullName;
    private String username;
    private String email;
    private int assignedCourseCount;

    private List<InstructorCourseResponse> courses;

    public InstructorDashboardResponse(
            Long instructorId,
            String fullName,
            String username,
            String email,
            int assignedCourseCount,
            List<InstructorCourseResponse> courses) {

        this.instructorId = instructorId;
        this.fullName = fullName;
        this.username = username;
        this.email = email;
        this.assignedCourseCount = assignedCourseCount;
        this.courses = courses;
    }

    public Long getInstructorId() {
        return instructorId;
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

    public int getAssignedCourseCount() {
        return assignedCourseCount;
    }

    public List<InstructorCourseResponse> getCourses() {
        return courses;
    }
}