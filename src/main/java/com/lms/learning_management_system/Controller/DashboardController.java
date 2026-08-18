package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Entity.Enrollment;
import com.lms.learning_management_system.Entity.QuizAttempt;
import com.lms.learning_management_system.Entity.User;
import com.lms.learning_management_system.Repository.AssignmentRepository;
import com.lms.learning_management_system.Repository.EnrollmentRepository;
import com.lms.learning_management_system.Repository.QuizAttemptRepository;
import com.lms.learning_management_system.Repository.UserRepository;
import com.lms.learning_management_system.dto.DashboardCourseResponse;
import com.lms.learning_management_system.dto.DashboardResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final UserRepository userRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final AssignmentRepository assignmentRepository;
    private final QuizAttemptRepository quizAttemptRepository;

    public DashboardController(
            UserRepository userRepository,
            EnrollmentRepository enrollmentRepository,
            AssignmentRepository assignmentRepository,
            QuizAttemptRepository quizAttemptRepository) {

        this.userRepository = userRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.assignmentRepository = assignmentRepository;
        this.quizAttemptRepository = quizAttemptRepository;
    }

    @GetMapping("/me")
    public DashboardResponse getMyDashboard(
            Authentication authentication) {

        User currentUser = userRepository
                .findByUsername(authentication.getName())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Logged-in user was not found"
                        )
                );

        List<Enrollment> enrollments =
                enrollmentRepository
                        .findByStudent_IdOrderByIdDesc(
                                currentUser.getId()
                        );

        List<Long> courseIds = enrollments
                .stream()
                .filter(enrollment ->
                        enrollment.getCourse() != null)
                .map(enrollment ->
                        enrollment.getCourse().getId())
                .distinct()
                .toList();

        long assignmentCount = courseIds.isEmpty()
                ? 0
                : assignmentRepository
                .countByCourse_IdIn(courseIds);

        long completedCourseCount = enrollments
                .stream()
                .filter(enrollment ->
                        enrollment.getProgressPercentage() >= 100)
                .count();

        List<QuizAttempt> quizAttempts =
                quizAttemptRepository.findByStudentId(
                        currentUser.getId()
                );

        int averageQuizScore =
                calculateAverageQuizScore(quizAttempts);

        List<DashboardCourseResponse> recentCourses =
                enrollments
                        .stream()
                        .filter(enrollment ->
                                enrollment.getCourse() != null)
                        .limit(3)
                        .map(enrollment ->
                                new DashboardCourseResponse(
                                        enrollment
                                                .getCourse()
                                                .getId(),
                                        enrollment
                                                .getCourse()
                                                .getCourseName(),
                                        enrollment
                                                .getCourse()
                                                .getDescription(),
                                        enrollment
                                                .getProgressPercentage()
                                )
                        )
                        .toList();

        return new DashboardResponse(
                currentUser.getFullName(),
                courseIds.size(),
                completedCourseCount,
                assignmentCount,
                averageQuizScore,
                recentCourses
        );
    }

    private int calculateAverageQuizScore(
            List<QuizAttempt> attempts) {

        int earnedMarks = 0;
        int possibleMarks = 0;

        for (QuizAttempt attempt : attempts) {

            if (attempt.getQuiz() == null ||
                    attempt.getQuiz().getTotalMarks() <= 0) {
                continue;
            }

            earnedMarks += Math.max(attempt.getScore(), 0);
            possibleMarks += attempt.getQuiz().getTotalMarks();
        }

        if (possibleMarks == 0) {
            return 0;
        }

        int percentage = Math.round(
                (earnedMarks * 100.0f) / possibleMarks
        );

        return Math.min(percentage, 100);
    }
}