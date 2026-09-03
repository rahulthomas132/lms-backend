package com.lms.learning_management_system.dto;

public class InstructorLessonResponse {

    private Long id;
    private String lessonTitle;
    private String content;

    private Long courseId;
    private String courseName;


    public InstructorLessonResponse(
            Long id,
            String lessonTitle,
            String content,
            Long courseId,
            String courseName) {

        this.id = id;
        this.lessonTitle = lessonTitle;
        this.content = content;
        this.courseId = courseId;
        this.courseName = courseName;
    }


    public Long getId() {
        return id;
    }


    public String getLessonTitle() {
        return lessonTitle;
    }


    public String getContent() {
        return content;
    }


    public Long getCourseId() {
        return courseId;
    }


    public String getCourseName() {
        return courseName;
    }
}