package com.lms.learning_management_system.dto;

import java.util.List;

public class DashboardResponse {

    private String fullName;
    private int enrolledCourses;
    private long completedCourses;
    private long assignments;
    private int quizScore;
    private List<DashboardCourseResponse> courses;

    public DashboardResponse(
            String fullName,
            int enrolledCourses,
            long completedCourses,
            long assignments,
            int quizScore,
            List<DashboardCourseResponse> courses) {

        this.fullName = fullName;
        this.enrolledCourses = enrolledCourses;
        this.completedCourses = completedCourses;
        this.assignments = assignments;
        this.quizScore = quizScore;
        this.courses = courses;
    }

    public String getFullName() {
        return fullName;
    }

    public int getEnrolledCourses() {
        return enrolledCourses;
    }

    public long getCompletedCourses() {
        return completedCourses;
    }

    public long getAssignments() {
        return assignments;
    }

    public int getQuizScore() {
        return quizScore;
    }

    public List<DashboardCourseResponse> getCourses() {
        return courses;
    }
}