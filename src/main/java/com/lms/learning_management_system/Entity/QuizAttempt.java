package com.lms.learning_management_system.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "quiz_attempts")
public class QuizAttempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;


    @ManyToOne
    @JoinColumn(name = "quiz_id")
    private Quiz quiz;


    private int score;
    private Integer instructorGrade;
    private String instructorFeedback;

    private LocalDateTime attemptDate;


    public QuizAttempt() {
    }


    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public User getStudent() {
        return student;
    }


    public void setStudent(User student) {
        this.student = student;
    }


    public Quiz getQuiz() {
        return quiz;
    }


    public void setQuiz(Quiz quiz) {
        this.quiz = quiz;
    }


    public int getScore() {
        return score;
    }


    public void setScore(int score) {
        this.score = score;
    }


    public LocalDateTime getAttemptDate() {
        return attemptDate;
    }


    public void setAttemptDate(LocalDateTime attemptDate) {
        this.attemptDate = attemptDate;
    }

    public Integer getInstructorGrade() {
        return instructorGrade;
    }

    public void setInstructorGrade(Integer instructorGrade) {
        this.instructorGrade = instructorGrade;
    }

    public String getInstructorFeedback() {
        return instructorFeedback;
    }

    public void setInstructorFeedback(String instructorFeedback) {
        this.instructorFeedback = instructorFeedback;
    }



}
