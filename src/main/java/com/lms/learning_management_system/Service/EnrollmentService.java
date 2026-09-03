package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.Course;
import com.lms.learning_management_system.Entity.Enrollment;
import com.lms.learning_management_system.Entity.User;
import com.lms.learning_management_system.Repository.CourseRepository;
import com.lms.learning_management_system.Repository.EnrollmentRepository;
import com.lms.learning_management_system.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;


    public EnrollmentService(
            EnrollmentRepository enrollmentRepository,
            UserRepository userRepository,
            CourseRepository courseRepository) {

        this.enrollmentRepository =
                enrollmentRepository;

        this.userRepository =
                userRepository;

        this.courseRepository =
                courseRepository;
    }


    // =====================================================
    // ADMIN - ENROLL PARTICULAR STUDENT
    // =====================================================

    public Enrollment enrollStudent(
            Long userId,
            Long courseId) {

        User student =
                userRepository
                        .findById(userId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Student not found."
                                )
                        );

        return createEnrollment(
                student,
                courseId
        );
    }


    // =====================================================
    // STUDENT - ENROLL THEMSELVES
    // =====================================================

    public Enrollment enrollCurrentStudent(
            String username,
            Long courseId) {

        User student =
                userRepository
                        .findByUsername(username)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Student not found."
                                )
                        );

        return createEnrollment(
                student,
                courseId
        );
    }


    // =====================================================
    // STUDENT - GET OWN ENROLLMENTS
    // =====================================================

    public List<Enrollment> getMyEnrollments(
            String username) {

        User student =
                userRepository
                        .findByUsername(username)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Student not found."
                                )
                        );

        return enrollmentRepository
                .findByStudent_IdOrderByIdDesc(
                        student.getId()
                );
    }


    // =====================================================
    // INSTRUCTOR - GET STUDENTS FROM ASSIGNED COURSES
    // =====================================================

    public List<Enrollment>
    getInstructorStudents(
            String username) {

        User instructor =
                userRepository
                        .findByUsername(username)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Instructor not found."
                                )
                        );

        return enrollmentRepository
                .findByCourse_Instructor_IdOrderByIdDesc(
                        instructor.getId()
                );
    }


    // =====================================================
    // ADMIN - GET ALL ENROLLMENTS
    // =====================================================

    public List<Enrollment> getAllEnrollments() {

        return enrollmentRepository
                .findAll();
    }


    // =====================================================
    // ADMIN - DELETE ENROLLMENT
    // =====================================================

    public void deleteEnrollment(
            Long id) {

        if (!enrollmentRepository
                .existsById(id)) {

            throw new RuntimeException(
                    "Enrollment not found."
            );
        }

        enrollmentRepository
                .deleteById(id);
    }


    // =====================================================
    // COMMON ENROLLMENT CREATION
    // =====================================================

    private Enrollment createEnrollment(
            User student,
            Long courseId) {

        Course course =
                courseRepository
                        .findById(courseId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Course not found."
                                )
                        );


        /*
         * Avoid duplicate enrollment.
         *
         * If student is already enrolled,
         * return the existing enrollment.
         */

        return enrollmentRepository
                .findFirstByStudent_IdAndCourse_IdOrderByIdDesc(
                        student.getId(),
                        courseId
                )
                .orElseGet(() -> {

                    Enrollment enrollment =
                            new Enrollment();

                    enrollment.setStudent(
                            student
                    );

                    enrollment.setCourse(
                            course
                    );

                    return enrollmentRepository
                            .save(enrollment);
                });
    }
}