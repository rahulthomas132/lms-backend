package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Entity.Course;
import com.lms.learning_management_system.Entity.Enrollment;
import com.lms.learning_management_system.Entity.User;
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

        this.enrollmentService =
                enrollmentService;
    }


    // =====================================================
    // STUDENT - VIEW OWN ENROLLMENTS
    // =====================================================

    @GetMapping("/me")
    public List<EnrollmentResponse>
    getMyEnrollments(
            Authentication authentication) {

        return enrollmentService
                .getMyEnrollments(
                        authentication.getName()
                )
                .stream()
                .map(this::convertToResponse)
                .toList();
    }


    // =====================================================
    // STUDENT - ENROLL SELF IN COURSE
    // =====================================================

    @PostMapping("/courses/{courseId}")
    public EnrollmentResponse
    enrollInCourse(
            @PathVariable Long courseId,
            Authentication authentication) {

        Enrollment enrollment =
                enrollmentService
                        .enrollCurrentStudent(
                                authentication.getName(),
                                courseId
                        );

        return convertToResponse(
                enrollment
        );
    }


    // =====================================================
    // INSTRUCTOR - VIEW STUDENTS IN ASSIGNED COURSES
    // =====================================================

    @GetMapping("/instructor/students")
    public List<EnrollmentResponse>
    getInstructorStudents(
            Authentication authentication) {

        return enrollmentService
                .getInstructorStudents(
                        authentication.getName()
                )
                .stream()
                .map(this::convertToResponse)
                .toList();
    }


    // =====================================================
    // ADMIN - VIEW ALL ENROLLMENTS
    // =====================================================

    @GetMapping
    public List<EnrollmentResponse>
    getAllEnrollments() {

        return enrollmentService
                .getAllEnrollments()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }


    // =====================================================
    // ADMIN - MANUALLY ENROLL STUDENT
    // =====================================================

    @PostMapping(
            "/admin/{userId}/courses/{courseId}"
    )
    public EnrollmentResponse
    enrollStudent(
            @PathVariable Long userId,
            @PathVariable Long courseId) {

        Enrollment enrollment =
                enrollmentService
                        .enrollStudent(
                                userId,
                                courseId
                        );

        return convertToResponse(
                enrollment
        );
    }


    // =====================================================
    // ADMIN - DELETE ENROLLMENT
    // =====================================================

    @DeleteMapping("/{id}")
    public String deleteEnrollment(
            @PathVariable Long id) {

        enrollmentService
                .deleteEnrollment(id);

        return "Enrollment deleted successfully";
    }


    // =====================================================
    // ENTITY -> DTO
    // =====================================================

    private EnrollmentResponse
    convertToResponse(
            Enrollment enrollment) {

        User student =
                enrollment.getStudent();

        Course course =
                enrollment.getCourse();


        // =================================================
        // STUDENT DATA
        // =================================================

        Long studentId = null;
        String studentName = null;
        String username = null;


        if (student != null) {

            studentId =
                    student.getId();

            studentName =
                    student.getFullName();

            username =
                    student.getUsername();


            if (
                    studentName == null ||
                            studentName.isBlank()
            ) {

                studentName =
                        username;
            }
        }


        // =================================================
        // COURSE DATA
        // =================================================

        Long courseId = null;
        String courseName = null;
        String courseDescription = null;


        if (course != null) {

            courseId =
                    course.getId();

            courseName =
                    course.getCourseName();

            courseDescription =
                    course.getDescription();
        }


        // =================================================
        // CREATE RESPONSE DTO
        // =================================================

        return new EnrollmentResponse(
                enrollment.getId(),
                studentId,
                studentName,
                username,
                courseId,
                courseName,
                courseDescription,
                enrollment.getProgressPercentage()
        );
    }
}