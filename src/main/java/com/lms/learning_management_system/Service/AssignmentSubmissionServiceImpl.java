package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.Assignment;
import com.lms.learning_management_system.Entity.AssignmentSubmission;
import com.lms.learning_management_system.Entity.User;
import com.lms.learning_management_system.dto.AssignmentGradeRequest;
import com.lms.learning_management_system.Repository.AssignmentRepository;
import com.lms.learning_management_system.Repository.AssignmentSubmissionRepository;
import com.lms.learning_management_system.Repository.EnrollmentRepository;
import com.lms.learning_management_system.Repository.UserRepository;
import com.lms.learning_management_system.dto.AssignmentSubmissionRequest;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.List;

@Service
public class AssignmentSubmissionServiceImpl
        implements AssignmentSubmissionService {

    private final AssignmentSubmissionRepository submissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;
    private final EnrollmentRepository enrollmentRepository;

    public AssignmentSubmissionServiceImpl(
            AssignmentSubmissionRepository submissionRepository,
            AssignmentRepository assignmentRepository,
            UserRepository userRepository,
            EnrollmentRepository enrollmentRepository) {

        this.submissionRepository = submissionRepository;
        this.assignmentRepository = assignmentRepository;
        this.userRepository = userRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    @Override
    public AssignmentSubmission createSubmission(
            AssignmentSubmission submission) {

        if (submission.getSubmittedAt() == null) {
            submission.setSubmittedAt(LocalDateTime.now());
        }

        if (submission.getStatus() == null
                || submission.getStatus().isBlank()) {
            submission.setStatus("SUBMITTED");
        }

        return submissionRepository.save(submission);
    }

    @Override
    public AssignmentSubmission gradeSubmission(
            Long submissionId,
            AssignmentGradeRequest request) {

        if (request == null || request.getScore() == null) {
            throw new RuntimeException("Score is required.");
        }

        if (request.getScore() < 0 || request.getScore() > 100) {
            throw new RuntimeException(
                    "Score must be between 0 and 100."
            );
        }

        AssignmentSubmission submission =
                getSubmissionById(submissionId);

        submission.setScore(request.getScore());
        submission.setFeedback(request.getFeedback());
        submission.setStatus("GRADED");

        return submissionRepository.save(submission);
    }

    @Override
    public List<AssignmentSubmission> getAllSubmissions() {
        return submissionRepository.findAll();
    }

    @Override
    public AssignmentSubmission getSubmissionById(Long id) {
        return submissionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Assignment submission not found."
                        )
                );
    }

    @Override
    public List<AssignmentSubmission> getSubmissionsByStudent(
            Long studentId) {

        return submissionRepository
                .findByStudent_IdOrderBySubmittedAtDesc(studentId);
    }

    @Override
    public List<AssignmentSubmission> getSubmissionsByAssignment(
            Long assignmentId) {

        return submissionRepository
                .findByAssignment_IdOrderBySubmittedAtDesc(
                        assignmentId
                );
    }

    @Override
    public void deleteSubmission(Long id) {

        if (!submissionRepository.existsById(id)) {
            throw new RuntimeException(
                    "Assignment submission not found."
            );
        }

        submissionRepository.deleteById(id);
    }

    @Override
    public AssignmentSubmission submitAssignment(
            Long assignmentId,
            AssignmentSubmissionRequest request,
            String username) {

        if (request == null
                || request.getSubmissionText() == null
                || request.getSubmissionText().isBlank()) {
            throw new RuntimeException(
                    "Assignment submission text cannot be empty."
            );
        }

        User student = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("Student not found.")
                );

        Assignment assignment = assignmentRepository
                .findById(assignmentId)
                .orElseThrow(() ->
                        new RuntimeException("Assignment not found.")
                );

        if (assignment.getCourse() == null) {
            throw new RuntimeException(
                    "This assignment is not linked to a course."
            );
        }

        boolean enrolled = enrollmentRepository
                .findFirstByStudent_IdAndCourse_IdOrderByIdDesc(
                        student.getId(),
                        assignment.getCourse().getId()
                )
                .isPresent();

        if (!enrolled) {
            throw new RuntimeException(
                    "You are not enrolled in this course."
            );
        }

        AssignmentSubmission submission = submissionRepository
                .findByStudent_IdAndAssignment_Id(
                        student.getId(),
                        assignmentId
                )
                .orElseGet(AssignmentSubmission::new);

        submission.setStudent(student);
        submission.setAssignment(assignment);
        submission.setSubmissionText(
                request.getSubmissionText().trim()
        );
        submission.setSubmittedAt(LocalDateTime.now());
        submission.setStatus("SUBMITTED");

        return submissionRepository.save(submission);
    }

    @Override
    public List<AssignmentSubmission> getMySubmissions(
            String username) {

        User student = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("Student not found.")
                );



        return submissionRepository
                .findByStudent_IdOrderBySubmittedAtDesc(
                        student.getId()
                );


    }
}