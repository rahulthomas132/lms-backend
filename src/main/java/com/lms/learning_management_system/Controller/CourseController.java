package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Entity.Course;
import com.lms.learning_management_system.Service.CourseService;
import com.lms.learning_management_system.dto.CourseResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @PostMapping
    public CourseResponse createCourse(
            @RequestBody Course course) {

        Course savedCourse = service.createCourse(course);

        return convertToResponse(savedCourse);
    }

    @GetMapping
    public List<CourseResponse> getAllCourses() {

        return service.getAllCourses()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public CourseResponse getCourse(
            @PathVariable Long id) {

        Course course = service.getCourseById(id);

        return convertToResponse(course);
    }

    @PutMapping("/{id}")
    public CourseResponse updateCourse(
            @PathVariable Long id,
            @RequestBody Course course) {

        Course updatedCourse =
                service.updateCourse(id, course);

        return convertToResponse(updatedCourse);
    }

    @DeleteMapping("/{id}")
    public String deleteCourse(
            @PathVariable Long id) {

        service.deleteCourse(id);

        return "Course Deleted Successfully";
    }

    private CourseResponse convertToResponse(
            Course course) {

        String instructorName = null;

        if (course.getInstructor() != null) {

            instructorName =
                    course.getInstructor().getFullName();

            if (instructorName == null ||
                    instructorName.isBlank()) {

                instructorName =
                        course.getInstructor().getUsername();
            }
        }

        return new CourseResponse(
                course.getId(),
                course.getCourseName(),
                course.getDescription(),
                instructorName
        );
    }
}