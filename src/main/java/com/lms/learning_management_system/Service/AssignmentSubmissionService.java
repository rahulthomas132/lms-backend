package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.AssignmentSubmission;
import com.lms.learning_management_system.dto.AssignmentSubmissionRequest;
import com.lms.learning_management_system.dto.AssignmentGradeRequest;
import java.util.List;

public interface AssignmentSubmissionService {

    // Keeps your previous submission functions working
    AssignmentSubmission createSubmission(
            AssignmentSubmission submission
    );

    AssignmentSubmission gradeSubmission(
            Long submissionId,
            AssignmentGradeRequest request
    );

    List<AssignmentSubmission> getAllSubmissions();

    AssignmentSubmission getSubmissionById(Long id);

    List<AssignmentSubmission> getSubmissionsByStudent(
            Long studentId
    );

    List<AssignmentSubmission> getSubmissionsByAssignment(
            Long assignmentId
    );

    void deleteSubmission(Long id);

    // New functions for the logged-in student
    AssignmentSubmission submitAssignment(
            Long assignmentId,
            AssignmentSubmissionRequest request,
            String username
    );

    List<AssignmentSubmission> getMySubmissions(
            String username
    );
}