package com.lms.learning_management_system.Repository;

import com.lms.learning_management_system.Entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository
        extends JpaRepository<Question, Long> {

    List<Question> findByQuiz_IdOrderByIdAsc(
            Long quizId
    );

    long countByQuiz_Id(Long quizId);
}