package com.lms.learning_management_system.Repository;

import com.lms.learning_management_system.Entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository
        extends JpaRepository<Enrollment, Long> {

    // =====================================================
    // STUDENT - GET OWN ENROLLMENTS
    // =====================================================

    List<Enrollment> findByStudent_IdOrderByIdDesc(
            Long studentId
    );


    // =====================================================
    // CHECK EXISTING STUDENT + COURSE ENROLLMENT
    // =====================================================

    Optional<Enrollment>
    findFirstByStudent_IdAndCourse_IdOrderByIdDesc(
            Long studentId,
            Long courseId
    );


    // =====================================================
    // INSTRUCTOR - GET STUDENTS FROM ASSIGNED COURSES
    // =====================================================

    List<Enrollment>
    findByCourse_Instructor_IdOrderByIdDesc(
            Long instructorId
    );
}