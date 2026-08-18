package com.lms.learning_management_system.Repository;
import java.util.Optional;
import com.lms.learning_management_system.Entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository
        extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findByStudent_IdOrderByIdDesc(
            Long studentId
    );

    Optional<Enrollment>
    findFirstByStudent_IdAndCourse_IdOrderByIdDesc(
            Long studentId,
            Long courseId
    );
}