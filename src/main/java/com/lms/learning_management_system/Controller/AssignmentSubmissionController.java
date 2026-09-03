package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Entity.Assignment;
import com.lms.learning_management_system.Entity.AssignmentSubmission;
import com.lms.learning_management_system.Entity.User;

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


    // =====================================================
    // STUDENT - SUBMIT / UPDATE ASSIGNMENT
    // =====================================================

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

        return convertToResponse(
                submission
        );
    }


    // =====================================================
    // STUDENT - VIEW OWN SUBMISSIONS
    // =====================================================

    @GetMapping("/me")
    public List<AssignmentSubmissionResponse>
    getMySubmissions(
            Authentication authentication) {

        return service
                .getMySubmissions(
                        authentication.getName()
                )
                .stream()
                .map(this::convertToResponse)
                .toList();
    }


    // =====================================================
    // INSTRUCTOR - VIEW SUBMISSIONS FOR ASSIGNMENT
    // =====================================================

    @GetMapping("/assignment/{assignmentId}")
    public List<AssignmentSubmissionResponse>
    getSubmissionsByAssignment(
            @PathVariable Long assignmentId) {

        return service
                .getSubmissionsByAssignment(
                        assignmentId
                )
                .stream()
                .map(this::convertToResponse)
                .toList();
    }


    // =====================================================
    // ADMIN - VIEW ALL SUBMISSIONS
    // =====================================================

    @GetMapping
    public List<AssignmentSubmissionResponse>
    getAllSubmissions() {

        return service
                .getAllSubmissions()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }


    // =====================================================
    // INSTRUCTOR / ADMIN - GRADE SUBMISSION
    // =====================================================

    @PutMapping("/{submissionId}/grade")
    public AssignmentSubmissionResponse gradeSubmission(
            @PathVariable Long submissionId,
            @RequestBody AssignmentGradeRequest request) {

        AssignmentSubmission submission =
                service.gradeSubmission(
                        submissionId,
                        request
                );

        return convertToResponse(
                submission
        );
    }


    // =====================================================
    // CONVERT ENTITY TO SAFE RESPONSE DTO
    // =====================================================

    private AssignmentSubmissionResponse convertToResponse(
            AssignmentSubmission submission) {

        Assignment assignment =
                submission.getAssignment();

        User student =
                submission.getStudent();


        Long courseId = null;
        String courseName = null;


        if (
                assignment != null &&
                        assignment.getCourse() != null
        ) {

            courseId =
                    assignment
                            .getCourse()
                            .getId();

            courseName =
                    assignment
                            .getCourse()
                            .getCourseName();
        }


        return new AssignmentSubmissionResponse(

                submission.getId(),

                student != null
                        ? student.getId()
                        : null,

                student != null
                        ? student.getFullName()
                        : null,

                student != null
                        ? student.getUsername()
                        : null,

                student != null
                        ? student.getEmail()
                        : null,

                assignment != null
                        ? assignment.getId()
                        : null,

                assignment != null
                        ? assignment.getTitle()
                        : null,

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