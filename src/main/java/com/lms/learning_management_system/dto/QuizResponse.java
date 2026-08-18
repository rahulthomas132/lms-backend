package com.lms.learning_management_system.dto;

public class QuizResponse {

    private Long id;
    private String title;
    private String description;
    private int totalMarks;
    private int questionCount;
    private Long courseId;
    private String courseName;

    public QuizResponse(
            Long id,
            String title,
            String description,
            int totalMarks,
            int questionCount,
            Long courseId,
            String courseName) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.totalMarks = totalMarks;
        this.questionCount = questionCount;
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

    public int getTotalMarks() {
        return totalMarks;
    }

    public int getQuestionCount() {
        return questionCount;
    }

    public Long getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }
}