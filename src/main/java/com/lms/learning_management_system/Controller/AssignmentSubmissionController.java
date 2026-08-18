package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Entity.Assignment;
import com.lms.learning_management_system.Entity.AssignmentSubmission;
import com.lms.learning_management_system.Service.AssignmentSubmissionService;
import com.lms.learning_management_system.dto.AssignmentGradeRequest;
import com.lms.learning_management_system.dto.AssignmentSubmissionRequest;
import com.lms.learning_management_system.dto.AssignmentSubmissionResponse;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignment-submissions")
public class AssignmentSubmissionController {

    private final AssignmentSubmissionService service;

    public AssignmentSubmissionController(
            AssignmentSubmissionService service) {

        this.service = service;
    }

    // Student submits or updates their own answer
    @PostMapping("/assignments/{assignmentId}")
    public AssignmentSubmissionResponse submitAssignment(
            @PathVariable Long assignmentId,
            @RequestBody AssignmentSubmissionRequest request,
            Authentication authentication) {

        AssignmentSubmission submission =
                service.submitAssignment(
                        assignmentId,
                        request,
                        authentication.getName()
                );

        return convertToResponse(submission);
    }

    // Student views only their own submissions
    @GetMapping("/me")
    public List<AssignmentSubmissionResponse> getMySubmissions(
            Authentication authentication) {

        return service.getMySubmissions(authentication.getName())
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Admin views every student's submission
    @GetMapping
    public List<AssignmentSubmissionResponse> getAllSubmissions() {

        return service.getAllSubmissions()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Admin gives marks and feedback
    @PutMapping("/{submissionId}/grade")
    public AssignmentSubmissionResponse gradeSubmission(
            @PathVariable Long submissionId,
            @RequestBody AssignmentGradeRequest request) {

        AssignmentSubmission submission =
                service.gradeSubmission(submissionId, request);

        return convertToResponse(submission);
    }

    private AssignmentSubmissionResponse convertToResponse(
            AssignmentSubmission submission) {

        Assignment assignment = submission.getAssignment();

        Long courseId = null;
        String courseName = null;

        if (assignment.getCourse() != null) {
            courseId = assignment.getCourse().getId();
            courseName =
                    assignment.getCourse().getCourseName();
        }

        return new AssignmentSubmissionResponse(
                submission.getId(),
                assignment.getId(),
                assignment.getTitle(),
                courseId,
                courseName,
                submission.getSubmissionText(),
                submission.getStatus(),
                submission.getSubmittedAt(),
                submission.getScore(),
                submission.getFeedback()
        );
    }
}