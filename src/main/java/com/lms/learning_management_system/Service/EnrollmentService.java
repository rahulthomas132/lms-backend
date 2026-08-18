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

        this.enrollmentRepository = enrollmentRepository;
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    // Admin can enroll a particular student
    public Enrollment enrollStudent(
            Long userId,
            Long courseId) {

        User student = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("Student not found.")
                );

        return createEnrollment(student, courseId);
    }

    // Logged-in student enrolls themselves
    public Enrollment enrollCurrentStudent(
            String username,
            Long courseId) {

        User student = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("Student not found.")
                );

        return createEnrollment(student, courseId);
    }

    public List<Enrollment> getMyEnrollments(
            String username) {

        User student = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("Student not found.")
                );

        return enrollmentRepository
                .findByStudent_IdOrderByIdDesc(student.getId());
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public void deleteEnrollment(Long id) {

        if (!enrollmentRepository.existsById(id)) {
            throw new RuntimeException("Enrollment not found.");
        }

        enrollmentRepository.deleteById(id);
    }

    private Enrollment createEnrollment(
            User student,
            Long courseId) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new RuntimeException("Course not found.")
                );

        return enrollmentRepository
                .findFirstByStudent_IdAndCourse_IdOrderByIdDesc(
                        student.getId(),
                        courseId
                )
                .orElseGet(() -> {
                    Enrollment enrollment = new Enrollment();
                    enrollment.setStudent(student);
                    enrollment.setCourse(course);

                    return enrollmentRepository.save(enrollment);
                });
    }
}