package com.lms.learning_management_system.dto;

public class InstructorLessonRequest {

    private String lessonTitle;
    private String content;


    public InstructorLessonRequest() {
    }


    public String getLessonTitle() {
        return lessonTitle;
    }


    public void setLessonTitle(String lessonTitle) {
        this.lessonTitle = lessonTitle;
    }


    public String getContent() {
        return content;
    }


    public void setContent(String content) {
        this.content = content;
    }
}