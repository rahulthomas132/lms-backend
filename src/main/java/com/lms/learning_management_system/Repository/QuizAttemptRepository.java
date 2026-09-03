package com.lms.learning_management_system.Repository;

import com.lms.learning_management_system.Entity.QuizAttempt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuizAttemptRepository
        extends JpaRepository<QuizAttempt, Long> {

    List<QuizAttempt> findByStudentId(Long studentId);

    List<QuizAttempt> findAllByOrderByAttemptDateDesc();

    List<QuizAttempt> findByQuiz_Id(Long quizId);
}