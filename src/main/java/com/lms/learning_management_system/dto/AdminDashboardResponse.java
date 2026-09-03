package com.lms.learning_management_system.dto;

public class AdminDashboardResponse {

    private long totalStudents;
    private long totalInstructors;
    private long totalCourses;
    private long totalEnrollments;

    private long completedEnrollments;
    private long inProgressEnrollments;
    private long totalQuizAttempts;
    private double averageCourseProgress;

    public AdminDashboardResponse() {
    }

    // Keeps your current dashboard code working
    public AdminDashboardResponse(
            long totalStudents,
            long totalInstructors,
            long totalCourses,
            long totalEnrollments) {

        this.totalStudents = totalStudents;
        this.totalInstructors = totalInstructors;
        this.totalCourses = totalCourses;
        this.totalEnrollments = totalEnrollments;
    }

    // New constructor for Live Intelligence
    public AdminDashboardResponse(
            long totalStudents,
            long totalInstructors,
            long totalCourses,
            long totalEnrollments,
            long completedEnrollments,
            long inProgressEnrollments,
            long totalQuizAttempts,
            double averageCourseProgress) {

        this.totalStudents = totalStudents;
        this.totalInstructors = totalInstructors;
        this.totalCourses = totalCourses;
        this.totalEnrollments = totalEnrollments;
        this.completedEnrollments = completedEnrollments;
        this.inProgressEnrollments = inProgressEnrollments;
        this.totalQuizAttempts = totalQuizAttempts;
        this.averageCourseProgress = averageCourseProgress;
    }

    public long getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(long totalStudents) {
        this.totalStudents = totalStudents;
    }

    public long getTotalInstructors() {
        return totalInstructors;
    }

    public void setTotalInstructors(long totalInstructors) {
        this.totalInstructors = totalInstructors;
    }

    public long getTotalCourses() {
        return totalCourses;
    }

    public void setTotalCourses(long totalCourses) {
        this.totalCourses = totalCourses;
    }

    public long getTotalEnrollments() {
        return totalEnrollments;
    }

    public void setTotalEnrollments(long totalEnrollments) {
        this.totalEnrollments = totalEnrollments;
    }

    public long getCompletedEnrollments() {
        return completedEnrollments;
    }

    public void setCompletedEnrollments(long completedEnrollments) {
        this.completedEnrollments = completedEnrollments;
    }

    public long getInProgressEnrollments() {
        return inProgressEnrollments;
    }

    public void setInProgressEnrollments(long inProgressEnrollments) {
        this.inProgressEnrollments = inProgressEnrollments;
    }

    public long getTotalQuizAttempts() {
        return totalQuizAttempts;
    }

    public void setTotalQuizAttempts(long totalQuizAttempts) {
        this.totalQuizAttempts = totalQuizAttempts;
    }

    public double getAverageCourseProgress() {
        return averageCourseProgress;
    }

    public void setAverageCourseProgress(
            double averageCourseProgress) {

        this.averageCourseProgress =
                averageCourseProgress;
    }
}