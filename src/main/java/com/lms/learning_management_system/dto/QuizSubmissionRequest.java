package com.lms.learning_management_system.dto;

import java.util.ArrayList;
import java.util.List;

public class QuizSubmissionRequest {

    private List<QuizAnswerRequest> answers =
            new ArrayList<>();

    public QuizSubmissionRequest() {
    }

    public List<QuizAnswerRequest> getAnswers() {
        return answers;
    }

    public void setAnswers(
            List<QuizAnswerRequest> answers) {

        this.answers = answers;
    }
}