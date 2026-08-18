package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Entity.Enrollment;
import com.lms.learning_management_system.Service.EnrollmentService;
import com.lms.learning_management_system.dto.EnrollmentResponse;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(
            EnrollmentService enrollmentService) {

        this.enrollmentService = enrollmentService;
    }

    // Logged-in student views only their enrollments
    @GetMapping("/me")
    public List<EnrollmentResponse> getMyEnrollments(
            Authentication authentication) {

        return enrollmentService
                .getMyEnrollments(authentication.getName())
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Logged-in student enrolls themselves
    @PostMapping("/courses/{courseId}")
    public EnrollmentResponse enrollInCourse(
            @PathVariable Long courseId,
            Authentication authentication) {

        Enrollment enrollment =
                enrollmentService.enrollCurrentStudent(
                        authentication.getName(),
                        courseId
                );

        return convertToResponse(enrollment);
    }

    // Admin views all enrollments
    @GetMapping
    public List<EnrollmentResponse> getAllEnrollments() {

        return enrollmentService.getAllEnrollments()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Admin manually enrolls a selected student
    @PostMapping("/admin/{userId}/courses/{courseId}")
    public EnrollmentResponse enrollStudent(
            @PathVariable Long userId,
            @PathVariable Long courseId) {

        Enrollment enrollment =
                enrollmentService.enrollStudent(userId, courseId);

        return convertToResponse(enrollment);
    }

    // Admin removes an enrollment
    @DeleteMapping("/{id}")
    public String deleteEnrollment(@PathVariable Long id) {

        enrollmentService.deleteEnrollment(id);

        return "Enrollment deleted successfully";
    }

    private EnrollmentResponse convertToResponse(
            Enrollment enrollment) {

        return new EnrollmentResponse(
                enrollment.getId(),
                enrollment.getCourse().getId(),
                enrollment.getCourse().getCourseName(),
                enrollment.getCourse().getDescription()
        );
    }
}