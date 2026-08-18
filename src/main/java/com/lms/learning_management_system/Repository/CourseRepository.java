package com.lms.learning_management_system.Repository;

import com.lms.learning_management_system.Entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByCourseNameContaining(String courseName);

}