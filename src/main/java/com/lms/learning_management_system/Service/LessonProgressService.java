package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.Enrollment;
import com.lms.learning_management_system.Entity.Lesson;
import com.lms.learning_management_system.Entity.LessonProgress;
import com.lms.learning_management_system.Entity.User;
import com.lms.learning_management_system.Repository.EnrollmentRepository;
import com.lms.learning_management_system.Repository.LessonProgressRepository;
import com.lms.learning_management_system.Repository.LessonRepository;
import com.lms.learning_management_system.Repository.UserRepository;
import com.lms.learning_management_system.dto.LessonProgressResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LessonProgressService {

    private final UserRepository userRepository;
    private final LessonRepository lessonRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final LessonProgressRepository progressRepository;

    public LessonProgressService(
            UserRepository userRepository,
            LessonRepository lessonRepository,
            EnrollmentRepository enrollmentRepository,
            LessonProgressRepository progressRepository) {

        this.userRepository = userRepository;
        this.lessonRepository = lessonRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.progressRepository = progressRepository;
    }

    @Transactional(readOnly = true)
    public List<Long> getCompletedLessonIds(
            String username) {

        User student = getCurrentUser(username);

        return progressRepository.findCompletedLessonIds(
                student.getId()
        );
    }

    @Transactional
    public LessonProgressResponse completeLesson(
            Long lessonId,
            String username) {

        User student = getCurrentUser(username);

        Lesson lesson = lessonRepository
                .findById(lessonId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Lesson was not found"
                        )
                );

        if (lesson.getCourse() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "This lesson is not connected to a course"
            );
        }

        Long courseId = lesson.getCourse().getId();

        Enrollment enrollment = enrollmentRepository
                .findFirstByStudent_IdAndCourse_IdOrderByIdDesc(
                        student.getId(),
                        courseId
                )
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.FORBIDDEN,
                                "You must enroll in this course first"
                        )
                );

        boolean alreadyCompleted =
                progressRepository
                        .existsByStudent_IdAndLesson_Id(
                                student.getId(),
                                lessonId
                        );

        if (!alreadyCompleted) {
            LessonProgress progress =
                    new LessonProgress(
                            student,
                            lesson,
                            LocalDateTime.now()
                    );

            progressRepository.save(progress);
        }

        long totalLessons =
                lessonRepository.countByCourse_Id(courseId);

        long completedLessons =
                progressRepository
                        .countByStudent_IdAndLesson_Course_Id(
                                student.getId(),
                                courseId
                        );

        int progressPercentage = totalLessons == 0
                ? 0
                : (int) Math.round(
                completedLessons * 100.0 /
                        totalLessons
        );

        progressPercentage =
                Math.min(progressPercentage, 100);

        enrollment.setProgressPercentage(
                progressPercentage
        );

        enrollmentRepository.save(enrollment);

        return new LessonProgressResponse(
                lessonId,
                true,
                completedLessons,
                totalLessons,
                progressPercentage
        );
    }

    private User getCurrentUser(String username) {

        return userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Logged-in user was not found"
                        )
                );
    }
}