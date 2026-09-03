package com.lms.learning_management_system.dto;

import java.util.List;

public class AdminStudentDetailsResponse {

    private Long studentId;
    private String fullName;
    private String username;
    private String email;
    private String role;

    private int enrolledCourses;
    private int completedCourses;

    private List<AdminCourseProgressResponse> courses;

    public AdminStudentDetailsResponse() {
    }

    public AdminStudentDetailsResponse(
            Long studentId,
            String fullName,
            String username,
            String email,
            String role,
            int enrolledCourses,
            int completedCourses,
            List<AdminCourseProgressResponse> courses) {

        this.studentId = studentId;
        this.fullName = fullName;
        this.username = username;
        this.email = email;
        this.role = role;
        this.enrolledCourses = enrolledCourses;
        this.completedCourses = completedCourses;
        this.courses = courses;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public int getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(int enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }

    public int getCompletedCourses() {
        return completedCourses;
    }

    public void setCompletedCourses(int completedCourses) {
        this.completedCourses = completedCourses;
    }

    public List<AdminCourseProgressResponse> getCourses() {
        return courses;
    }

    public void setCourses(
            List<AdminCourseProgressResponse> courses) {

        this.courses = courses;
    }
}