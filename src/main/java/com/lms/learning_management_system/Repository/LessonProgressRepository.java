package com.lms.learning_management_system.Repository;

import com.lms.learning_management_system.Entity.LessonProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LessonProgressRepository
        extends JpaRepository<LessonProgress, Long> {

    boolean existsByStudent_IdAndLesson_Id(
            Long studentId,
            Long lessonId
    );

    long countByStudent_IdAndLesson_Course_Id(
            Long studentId,
            Long courseId
    );

    @Query("""
            SELECT progress.lesson.id
            FROM LessonProgress progress
            WHERE progress.student.id = :studentId
            """)
    List<Long> findCompletedLessonIds(
            @Param("studentId") Long studentId
    );
}