package com.lms.learning_management_system.dto;

public class LessonProgressResponse {

    private Long lessonId;
    private boolean completed;
    private long completedLessons;
    private long totalLessons;
    private int progressPercentage;

    public LessonProgressResponse(
            Long lessonId,
            boolean completed,
            long completedLessons,
            long totalLessons,
            int progressPercentage) {

        this.lessonId = lessonId;
        this.completed = completed;
        this.completedLessons = completedLessons;
        this.totalLessons = totalLessons;
        this.progressPercentage = progressPercentage;
    }

    public Long getLessonId() {
        return lessonId;
    }

    public boolean isCompleted() {
        return completed;
    }

    public long getCompletedLessons() {
        return completedLessons;
    }

    public long getTotalLessons() {
        return totalLessons;
    }

    public int getProgressPercentage() {
        return progressPercentage;
    }
}