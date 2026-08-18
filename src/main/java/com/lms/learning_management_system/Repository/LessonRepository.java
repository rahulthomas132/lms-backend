package com.lms.learning_management_system.Repository;

import com.lms.learning_management_system.Entity.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LessonRepository
        extends JpaRepository<Lesson, Long> {

    long countByCourse_Id(Long courseId);
}