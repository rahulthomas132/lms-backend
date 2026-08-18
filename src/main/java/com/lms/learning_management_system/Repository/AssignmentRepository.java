package com.lms.learning_management_system.Repository;

import com.lms.learning_management_system.Entity.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;

public interface AssignmentRepository
        extends JpaRepository<Assignment, Long> {

    long countByCourse_IdIn(Collection<Long> courseIds);
}