package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.Course;
import com.lms.learning_management_system.Repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository repository;

    public CourseServiceImpl(CourseRepository repository) {
        this.repository = repository;
    }

    // =====================================================
    // CREATE COURSE
    // =====================================================

    @Override
    public Course createCourse(Course course) {

        return repository.save(course);
    }


    // =====================================================
    // GET ALL COURSES
    // =====================================================

    @Override
    public List<Course> getAllCourses() {

        return repository.findAll();
    }


    // =====================================================
    // GET COURSE BY ID
    // =====================================================

    @Override
    public Course getCourseById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Course not found with id: " + id
                        )
                );
    }


    // =====================================================
    // UPDATE COURSE
    // =====================================================

    @Override
    public Course updateCourse(
            Long id,
            Course course) {

        Course existing =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Course not found with id: " + id
                                )
                        );


        // Correct field: courseName
        existing.setCourseName(
                course.getCourseName()
        );


        existing.setDescription(
                course.getDescription()
        );


        // Only replace instructor when one
        // is actually supplied.
        if (course.getInstructor() != null) {

            existing.setInstructor(
                    course.getInstructor()
            );
        }


        return repository.save(existing);
    }


    // =====================================================
    // DELETE COURSE
    // =====================================================

    @Override
    public void deleteCourse(Long id) {

        if (!repository.existsById(id)) {

            throw new RuntimeException(
                    "Course not found with id: " + id
            );
        }

        repository.deleteById(id);
    }
}