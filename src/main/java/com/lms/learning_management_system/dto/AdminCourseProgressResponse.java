package com.lms.learning_management_system.dto;

public class AdminCourseProgressResponse {

    private Long enrollmentId;
    private Long courseId;
    private String courseName;

    private int progressPercentage;

    private long completedLessons;

    private boolean completed;

    public AdminCourseProgressResponse() {
    }

    public AdminCourseProgressResponse(
            Long enrollmentId,
            Long courseId,
            String courseName,
            int progressPercentage,
            long completedLessons,
            boolean completed) {

        this.enrollmentId = enrollmentId;
        this.courseId = courseId;
        this.courseName = courseName;
        this.progressPercentage = progressPercentage;
        this.completedLessons = completedLessons;
        this.completed = completed;
    }

    public Long getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(Long enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getProgressPercentage() {
        return progressPercentage;
    }

    public void setProgressPercentage(int progressPercentage) {
        this.progressPercentage = progressPercentage;
    }

    public long getCompletedLessons() {
        return completedLessons;
    }

    public void setCompletedLessons(long completedLessons) {
        this.completedLessons = completedLessons;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}