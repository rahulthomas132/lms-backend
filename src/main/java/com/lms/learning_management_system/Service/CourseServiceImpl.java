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

    @Override
    public Course createCourse(Course course) {
        return repository.save(course);
    }

    @Override
    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    @Override
    public Course getCourseById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    @Override
    public Course updateCourse(Long id, Course course) {

        Course existing = repository.findById(id).orElseThrow();

        existing.setTitle(course.getTitle());
        existing.setDescription(course.getDescription());

        return repository.save(existing);
    }

    @Override
    public void deleteCourse(Long id) {
        repository.deleteById(id);
    }

}
