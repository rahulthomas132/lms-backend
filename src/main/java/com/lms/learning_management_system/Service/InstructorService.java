package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.Course;
import com.lms.learning_management_system.Entity.User;
import com.lms.learning_management_system.Repository.CourseRepository;
import com.lms.learning_management_system.Repository.UserRepository;
import com.lms.learning_management_system.dto.InstructorCourseResponse;
import com.lms.learning_management_system.dto.InstructorDashboardResponse;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.lms.learning_management_system.Entity.Lesson;

import com.lms.learning_management_system.Repository.LessonRepository;

import com.lms.learning_management_system.dto.InstructorLessonRequest;
import com.lms.learning_management_system.dto.InstructorLessonResponse;
import com.lms.learning_management_system.Entity.Assignment;

import com.lms.learning_management_system.Repository.AssignmentRepository;

import com.lms.learning_management_system.dto.InstructorAssignmentRequest;
import com.lms.learning_management_system.dto.InstructorAssignmentResponse;

import java.util.List;


@Service
public class InstructorService {

    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final LessonRepository lessonRepository;
    private final AssignmentRepository assignmentRepository;


    public InstructorService(
            UserRepository userRepository,
            CourseRepository courseRepository,
            LessonRepository lessonRepository,
            AssignmentRepository assignmentRepository) {

        this.userRepository =
                userRepository;

        this.courseRepository =
                courseRepository;

        this.lessonRepository =
                lessonRepository;

        this.assignmentRepository =
                assignmentRepository;
    }


    // =====================================================
    // INSTRUCTOR DASHBOARD
    // =====================================================

    public InstructorDashboardResponse getDashboard(
            String username) {

        User instructor =
                userRepository
                        .findByUsername(username)
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Instructor account not found"
                                )
                        );


        if (
                instructor.getRole() == null ||
                        !"INSTRUCTOR".equalsIgnoreCase(
                                instructor
                                        .getRole()
                                        .getRoleName()
                        )
        ) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Only instructors can access this dashboard"
            );
        }


        List<Course> assignedCourses =
                courseRepository
                        .findAll()
                        .stream()
                        .filter(course ->
                                course.getInstructor() != null &&
                                        course.getInstructor()
                                                .getId()
                                                .equals(
                                                        instructor.getId()
                                                )
                        )
                        .toList();


        List<InstructorCourseResponse>
                courseResponses =
                assignedCourses
                        .stream()
                        .map(course ->
                                new InstructorCourseResponse(
                                        course.getId(),
                                        course.getCourseName(),
                                        course.getDescription()
                                )
                        )
                        .toList();


        return new InstructorDashboardResponse(

                instructor.getId(),

                instructor.getFullName(),

                instructor.getUsername(),

                instructor.getEmail(),

                courseResponses.size(),

                courseResponses
        );
    }

    // =====================================================
// GET ASSIGNMENTS OF ASSIGNED COURSE
// =====================================================

    public List<InstructorAssignmentResponse> getAssignments(
            String username,
            Long courseId) {

        Course course =
                findInstructorCourse(
                        username,
                        courseId
                );


        return assignmentRepository
                .findAll()
                .stream()
                .filter(assignment ->
                        assignment.getCourse() != null &&
                                assignment.getCourse().getId() != null &&
                                assignment.getCourse()
                                        .getId()
                                        .equals(course.getId())
                )
                .map(this::convertAssignment)
                .toList();
    }


// =====================================================
// CREATE ASSIGNMENT
// =====================================================

    public InstructorAssignmentResponse createAssignment(
            String username,
            Long courseId,
            InstructorAssignmentRequest request) {

        Course course =
                findInstructorCourse(
                        username,
                        courseId
                );


        validateAssignmentRequest(
                request
        );


        Assignment assignment =
                new Assignment();


        assignment.setTitle(
                request.getTitle()
                        .trim()
        );


        assignment.setDescription(
                request.getDescription()
                        .trim()
        );


        assignment.setCourse(
                course
        );


        Assignment savedAssignment =
                assignmentRepository.save(
                        assignment
                );


        return convertAssignment(
                savedAssignment
        );
    }


// =====================================================
// UPDATE ASSIGNMENT
// =====================================================

    public InstructorAssignmentResponse updateAssignment(
            String username,
            Long assignmentId,
            InstructorAssignmentRequest request) {

        Assignment assignment =
                findInstructorAssignment(
                        username,
                        assignmentId
                );


        validateAssignmentRequest(
                request
        );


        assignment.setTitle(
                request.getTitle()
                        .trim()
        );


        assignment.setDescription(
                request.getDescription()
                        .trim()
        );


        Assignment updatedAssignment =
                assignmentRepository.save(
                        assignment
                );


        return convertAssignment(
                updatedAssignment
        );
    }


// =====================================================
// DELETE ASSIGNMENT
// =====================================================

    public void deleteAssignment(
            String username,
            Long assignmentId) {

        Assignment assignment =
                findInstructorAssignment(
                        username,
                        assignmentId
                );


        assignmentRepository.delete(
                assignment
        );
    }


// =====================================================
// FIND ASSIGNMENT OWNED BY INSTRUCTOR
// =====================================================

    private Assignment findInstructorAssignment(
            String username,
            Long assignmentId) {

        User instructor =
                findInstructor(
                        username
                );


        Assignment assignment =
                assignmentRepository
                        .findById(
                                assignmentId
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Assignment not found"
                                )
                        );


        if (
                assignment.getCourse() == null ||
                        assignment.getCourse()
                                .getInstructor() == null ||
                        assignment.getCourse()
                                .getInstructor()
                                .getId() == null ||
                        !assignment.getCourse()
                                .getInstructor()
                                .getId()
                                .equals(
                                        instructor.getId()
                                )
        ) {

            throw new RuntimeException(
                    "You are not authorized to manage this assignment"
            );
        }


        return assignment;
    }


// =====================================================
// VALIDATE ASSIGNMENT
// =====================================================

    private void validateAssignmentRequest(
            InstructorAssignmentRequest request) {

        if (
                request == null ||
                        request.getTitle() == null ||
                        request.getTitle()
                                .trim()
                                .isEmpty()
        ) {

            throw new RuntimeException(
                    "Assignment title is required"
            );
        }


        if (
                request.getDescription() == null ||
                        request.getDescription()
                                .trim()
                                .isEmpty()
        ) {

            throw new RuntimeException(
                    "Assignment description is required"
            );
        }
    }


// =====================================================
// CONVERT ASSIGNMENT
// =====================================================

    private InstructorAssignmentResponse convertAssignment(
            Assignment assignment) {

        Course course =
                assignment.getCourse();


        return new InstructorAssignmentResponse(

                assignment.getId(),

                assignment.getTitle(),

                assignment.getDescription(),

                course != null
                        ? course.getId()
                        : null,

                course != null
                        ? course.getCourseName()
                        : "Unknown Course"
        );
    }

    // =====================================================
// GET LESSONS OF ASSIGNED COURSE
// =====================================================

    public List<InstructorLessonResponse> getLessons(
            String username,
            Long courseId) {

        Course course =
                findInstructorCourse(
                        username,
                        courseId
                );


        return lessonRepository
                .findAll()
                .stream()
                .filter(lesson ->
                        lesson.getCourse() != null &&
                                lesson.getCourse().getId() != null &&
                                lesson.getCourse()
                                        .getId()
                                        .equals(course.getId())
                )
                .map(this::convertLesson)
                .toList();
    }


// =====================================================
// CREATE LESSON
// =====================================================

    public InstructorLessonResponse createLesson(
            String username,
            Long courseId,
            InstructorLessonRequest request) {

        Course course =
                findInstructorCourse(
                        username,
                        courseId
                );


        validateLessonRequest(
                request
        );


        Lesson lesson =
                new Lesson();


        lesson.setLessonTitle(
                request.getLessonTitle()
                        .trim()
        );


        lesson.setContent(
                request.getContent()
                        .trim()
        );


        lesson.setCourse(
                course
        );


        Lesson savedLesson =
                lessonRepository.save(
                        lesson
                );


        return convertLesson(
                savedLesson
        );
    }


// =====================================================
// UPDATE LESSON
// =====================================================

    public InstructorLessonResponse updateLesson(
            String username,
            Long lessonId,
            InstructorLessonRequest request) {

        Lesson lesson =
                findInstructorLesson(
                        username,
                        lessonId
                );


        validateLessonRequest(
                request
        );


        lesson.setLessonTitle(
                request.getLessonTitle()
                        .trim()
        );


        lesson.setContent(
                request.getContent()
                        .trim()
        );


        Lesson updatedLesson =
                lessonRepository.save(
                        lesson
                );


        return convertLesson(
                updatedLesson
        );
    }


// =====================================================
// DELETE LESSON
// =====================================================

    public void deleteLesson(
            String username,
            Long lessonId) {

        Lesson lesson =
                findInstructorLesson(
                        username,
                        lessonId
                );


        lessonRepository.delete(
                lesson
        );
    }


// =====================================================
// FIND COURSE OWNED BY LOGGED-IN INSTRUCTOR
// =====================================================

    private Course findInstructorCourse(
            String username,
            Long courseId) {

        User instructor =
                findInstructor(
                        username
                );


        Course course =
                courseRepository
                        .findById(courseId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Course not found"
                                )
                        );


        if (
                course.getInstructor() == null ||
                        course.getInstructor().getId() == null ||
                        !course.getInstructor()
                                .getId()
                                .equals(
                                        instructor.getId()
                                )
        ) {

            throw new RuntimeException(
                    "You are not authorized to manage this course"
            );
        }


        return course;
    }


// =====================================================
// FIND LESSON OWNED BY LOGGED-IN INSTRUCTOR
// =====================================================

    private Lesson findInstructorLesson(
            String username,
            Long lessonId) {

        User instructor =
                findInstructor(
                        username
                );


        Lesson lesson =
                lessonRepository
                        .findById(lessonId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Lesson not found"
                                )
                        );


        if (
                lesson.getCourse() == null ||
                        lesson.getCourse()
                                .getInstructor() == null ||
                        lesson.getCourse()
                                .getInstructor()
                                .getId() == null ||
                        !lesson.getCourse()
                                .getInstructor()
                                .getId()
                                .equals(
                                        instructor.getId()
                                )
        ) {

            throw new RuntimeException(
                    "You are not authorized to manage this lesson"
            );
        }


        return lesson;
    }


// =====================================================
// FIND LOGGED-IN INSTRUCTOR
// =====================================================

    private User findInstructor(
            String username) {

        User instructor =
                userRepository
                        .findByUsername(
                                username
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Instructor account not found"
                                )
                        );


        if (
                instructor.getRole() == null ||
                        !"INSTRUCTOR".equalsIgnoreCase(
                                instructor
                                        .getRole()
                                        .getRoleName()
                        )
        ) {

            throw new RuntimeException(
                    "Only instructors can perform this operation"
            );
        }


        return instructor;
    }


// =====================================================
// VALIDATE LESSON
// =====================================================

    private void validateLessonRequest(
            InstructorLessonRequest request) {

        if (
                request == null ||
                        request.getLessonTitle() == null ||
                        request.getLessonTitle()
                                .trim()
                                .isEmpty()
        ) {

            throw new RuntimeException(
                    "Lesson title is required"
            );
        }


        if (
                request.getContent() == null ||
                        request.getContent()
                                .trim()
                                .isEmpty()
        ) {

            throw new RuntimeException(
                    "Lesson content is required"
            );
        }
    }


// =====================================================
// CONVERT LESSON
// =====================================================

    private InstructorLessonResponse convertLesson(
            Lesson lesson) {

        Course course =
                lesson.getCourse();


        return new InstructorLessonResponse(

                lesson.getId(),

                lesson.getLessonTitle(),

                lesson.getContent(),

                course != null
                        ? course.getId()
                        : null,

                course != null
                        ? course.getCourseName()
                        : "Unknown Course"
        );
    }
}