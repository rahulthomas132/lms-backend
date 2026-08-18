package com.lms.learning_management_system.Repository;

import com.lms.learning_management_system.Entity.AssignmentSubmission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AssignmentSubmissionRepository
        extends JpaRepository<AssignmentSubmission, Long> {

    Optional<AssignmentSubmission>
    findByStudent_IdAndAssignment_Id(
            Long studentId,
            Long assignmentId
    );

    List<AssignmentSubmission>
    findByStudent_IdOrderBySubmittedAtDesc(
            Long studentId
    );

    List<AssignmentSubmission>
    findByAssignment_IdOrderBySubmittedAtDesc(
            Long assignmentId
    );
}