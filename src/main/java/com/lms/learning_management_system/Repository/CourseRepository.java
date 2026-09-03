package com.lms.learning_management_system.Repository;

import com.lms.learning_management_system.Entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface CourseRepository
        extends JpaRepository<Course, Long> {

    List<Course> findByInstructor_Id(Long instructorId);
}