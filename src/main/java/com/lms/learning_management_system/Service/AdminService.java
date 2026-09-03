package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.Course;
import com.lms.learning_management_system.Entity.Enrollment;
import com.lms.learning_management_system.Entity.Quiz;
import com.lms.learning_management_system.Entity.User;

import com.lms.learning_management_system.Repository.CourseRepository;
import com.lms.learning_management_system.Repository.EnrollmentRepository;
import com.lms.learning_management_system.Repository.LessonProgressRepository;
import com.lms.learning_management_system.Repository.QuizAttemptRepository;
import com.lms.learning_management_system.Repository.UserRepository;

import com.lms.learning_management_system.dto.AdminCourseProgressResponse;
import com.lms.learning_management_system.dto.AdminDashboardResponse;
import com.lms.learning_management_system.dto.AdminInstructorResponse;
import com.lms.learning_management_system.dto.AdminQuizAttemptResponse;
import com.lms.learning_management_system.dto.AdminStudentDetailsResponse;
import com.lms.learning_management_system.dto.AdminStudentResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AdminService {


    // =====================================================
    // REPOSITORIES
    // =====================================================

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private LessonProgressRepository lessonProgressRepository;

    @Autowired
    private QuizAttemptRepository quizAttemptRepository;


    // =====================================================
    // ADMIN DASHBOARD STATISTICS
    // =====================================================

    public AdminDashboardResponse getDashboardStatistics() {

        long totalStudents =
                userRepository.countByRole_RoleName(
                        "STUDENT"
                );

        long totalInstructors =
                userRepository.countByRole_RoleName(
                        "INSTRUCTOR"
                );

        long totalCourses =
                courseRepository.count();

        long totalEnrollments =
                enrollmentRepository.count();


        List<Enrollment> enrollments =
                enrollmentRepository.findAll();


        long completedEnrollments =
                enrollments
                        .stream()
                        .filter(enrollment ->
                                enrollment.getProgressPercentage() >= 100
                        )
                        .count();


        long inProgressEnrollments =
                totalEnrollments -
                        completedEnrollments;


        double averageCourseProgress =
                enrollments.isEmpty()

                        ? 0

                        : Math.round(
                        enrollments
                                .stream()
                                .mapToInt(
                                        Enrollment
                                                ::getProgressPercentage
                                )
                                .average()
                                .orElse(0) * 100
                ) / 100.0;


        long totalQuizAttempts =
                quizAttemptRepository.count();


        return new AdminDashboardResponse(
                totalStudents,
                totalInstructors,
                totalCourses,
                totalEnrollments,
                completedEnrollments,
                inProgressEnrollments,
                totalQuizAttempts,
                averageCourseProgress
        );
    }


    // =====================================================
    // GET ALL STUDENTS
    // =====================================================

    public List<AdminStudentResponse> getAllStudents() {

        List<User> students =
                userRepository.findByRole_RoleName(
                        "STUDENT"
                );


        return students
                .stream()
                .map(user ->
                        new AdminStudentResponse(
                                user.getId(),
                                user.getFullName(),
                                user.getUsername(),
                                user.getEmail(),
                                user.getRole() != null
                                        ? user.getRole().getRoleName()
                                        : "STUDENT"
                        )
                )
                .toList();
    }


    // =====================================================
    // GET ONE STUDENT
    // =====================================================

    public AdminStudentResponse getStudentById(
            Long id) {

        User user =
                findStudent(id);


        return new AdminStudentResponse(
                user.getId(),
                user.getFullName(),
                user.getUsername(),
                user.getEmail(),
                user.getRole() != null
                        ? user.getRole().getRoleName()
                        : "STUDENT"
        );
    }


    // =====================================================
    // GET FULL STUDENT DETAILS
    // =====================================================

    public AdminStudentDetailsResponse getStudentDetails(
            Long studentId) {


        // -------------------------------------------------
        // 1. FIND STUDENT
        // -------------------------------------------------

        User student =
                findStudent(
                        studentId
                );


        // -------------------------------------------------
        // 2. GET STUDENT ENROLLMENTS
        // -------------------------------------------------

        List<Enrollment> enrollments =
                enrollmentRepository
                        .findByStudent_IdOrderByIdDesc(
                                studentId
                        );


        // -------------------------------------------------
        // 3. BUILD COURSE PROGRESS DATA
        // -------------------------------------------------

        List<AdminCourseProgressResponse> courseResponses =
                enrollments
                        .stream()
                        .map(enrollment -> {

                            Course course =
                                    enrollment.getCourse();


                            Long courseId =
                                    course != null
                                            ? course.getId()
                                            : null;


                            long completedLessons = 0;


                            if (courseId != null) {

                                completedLessons =
                                        lessonProgressRepository
                                                .countByStudent_IdAndLesson_Course_Id(
                                                        studentId,
                                                        courseId
                                                );
                            }


                            int progress =
                                    enrollment
                                            .getProgressPercentage();


                            boolean completed =
                                    progress >= 100;


                            return new AdminCourseProgressResponse(
                                    enrollment.getId(),
                                    courseId,

                                    course != null
                                            ? course.getCourseName()
                                            : "Unknown Course",

                                    progress,
                                    completedLessons,
                                    completed
                            );
                        })
                        .toList();


        // -------------------------------------------------
        // 4. COUNT COMPLETED COURSES
        // -------------------------------------------------

        int completedCourses =
                (int) courseResponses
                        .stream()
                        .filter(
                                AdminCourseProgressResponse
                                        ::isCompleted
                        )
                        .count();


        // -------------------------------------------------
        // 5. RETURN STUDENT DETAILS
        // -------------------------------------------------

        return new AdminStudentDetailsResponse(
                student.getId(),
                student.getFullName(),
                student.getUsername(),
                student.getEmail(),

                student.getRole() != null
                        ? student.getRole().getRoleName()
                        : "STUDENT",

                courseResponses.size(),
                completedCourses,
                courseResponses
        );
    }


    // =====================================================
    // GET ALL INSTRUCTORS
    // =====================================================

    public List<AdminInstructorResponse> getInstructors() {

        List<User> instructors =
                userRepository
                        .findByRole_RoleName(
                                "INSTRUCTOR"
                        );


        List<Course> courses =
                courseRepository
                        .findAll();


        return instructors
                .stream()
                .map(instructor -> {


                    List<String> assignedCourses =
                            courses
                                    .stream()
                                    .filter(course ->

                                            course.getInstructor() != null

                                                    &&

                                                    course.getInstructor()
                                                            .getId() != null

                                                    &&

                                                    course.getInstructor()
                                                            .getId()
                                                            .equals(
                                                                    instructor.getId()
                                                            )
                                    )
                                    .map(
                                            Course::getCourseName
                                    )
                                    .toList();


                    return new AdminInstructorResponse(

                            instructor.getId(),

                            instructor.getFullName(),

                            instructor.getUsername(),

                            instructor.getEmail(),

                            instructor.getRole() != null
                                    ? instructor
                                    .getRole()
                                    .getRoleName()
                                    : "INSTRUCTOR",

                            assignedCourses.size(),

                            assignedCourses
                    );
                })
                .toList();
    }
    // =====================================================
// ASSIGN COURSE TO INSTRUCTOR
// =====================================================

    public Course assignCourseToInstructor(
            Long instructorId,
            Long courseId) {

        User instructor =
                userRepository
                        .findById(instructorId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Instructor not found"
                                )
                        );


        if (
                instructor.getRole() == null ||
                        !"INSTRUCTOR".equalsIgnoreCase(
                                instructor.getRole()
                                        .getRoleName()
                        )
        ) {

            throw new RuntimeException(
                    "Selected user is not an instructor"
            );
        }


        Course course =
                courseRepository
                        .findById(courseId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Course not found"
                                )
                        );


        course.setInstructor(
                instructor
        );


        return courseRepository.save(
                course
        );
    }


    // =====================================================
    // GET ALL QUIZ ATTEMPTS
    // =====================================================

    public List<AdminQuizAttemptResponse> getAllQuizAttempts() {

        return quizAttemptRepository
                .findAllByOrderByAttemptDateDesc()
                .stream()
                .map(attempt -> {


                    User student =
                            attempt.getStudent();


                    Quiz quiz =
                            attempt.getQuiz();


                    Course course =
                            quiz != null
                                    ? quiz.getCourse()
                                    : null;


                    return new AdminQuizAttemptResponse(

                            attempt.getId(),


                            // Student ID
                            student != null
                                    ? student.getId()
                                    : null,


                            // Student Name
                            student != null
                                    ? student.getFullName()
                                    : "Unknown Student",


                            // Username
                            student != null
                                    ? student.getUsername()
                                    : "Unknown",


                            // Quiz ID
                            quiz != null
                                    ? quiz.getId()
                                    : null,


                            // Quiz Title
                            quiz != null
                                    ? quiz.getTitle()
                                    : "Unknown Quiz",


                            // Course ID
                            course != null
                                    ? course.getId()
                                    : null,


                            // Course Name
                            course != null
                                    ? course.getCourseName()
                                    : "Unknown Course",


                            // Score
                            attempt.getScore(),


                            // Attempt Date
                            attempt.getAttemptDate()
                    );
                })
                .toList();
    }
// =====================================================
// DELETE INSTRUCTOR
// =====================================================

    public void deleteInstructor(Long instructorId) {

        // Find instructor
        User instructor =
                userRepository
                        .findById(instructorId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Instructor not found"
                                )
                        );


        // Validate role
        if (
                instructor.getRole() == null ||
                        !"INSTRUCTOR".equalsIgnoreCase(
                                instructor.getRole()
                                        .getRoleName()
                        )
        ) {

            throw new RuntimeException(
                    "Selected user is not an instructor"
            );
        }


        // Remove instructor from assigned courses
        List<Course> assignedCourses =
                courseRepository
                        .findAll()
                        .stream()
                        .filter(course ->
                                course.getInstructor() != null &&
                                        course.getInstructor()
                                                .getId()
                                                .equals(instructorId)
                        )
                        .toList();


        assignedCourses.forEach(
                course ->
                        course.setInstructor(null)
        );


        courseRepository.saveAll(
                assignedCourses
        );


        // Delete instructor account
        userRepository.delete(
                instructor
        );
    }

    // =====================================================
    // PRIVATE - STUDENT VALIDATION
    // =====================================================

    private User findStudent(
            Long studentId) {

        User user =
                userRepository
                        .findById(
                                studentId
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Student not found"
                                )
                        );


        if (
                user.getRole() == null

                        ||

                        !"STUDENT".equalsIgnoreCase(
                                user.getRole()
                                        .getRoleName()
                        )
        ) {

            throw new RuntimeException(
                    "Selected user is not a student"
            );
        }


        return user;
    }
}