package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.Assignment;
import com.lms.learning_management_system.Repository.AssignmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssignmentService {

    private final AssignmentRepository repository;

    public AssignmentService(AssignmentRepository repository) {
        this.repository = repository;
    }

    public Assignment createAssignment(Assignment assignment) {
        return repository.save(assignment);
    }

    public List<Assignment> getAllAssignments() {
        return repository.findAll();
    }

    public Assignment getAssignmentById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public Assignment updateAssignment(Long id, Assignment assignment) {

        Assignment existing = repository.findById(id).orElseThrow();

        existing.setTitle(assignment.getTitle());
        existing.setDescription(assignment.getDescription());
        existing.setCourse(assignment.getCourse());

        return repository.save(existing);
    }

    public void deleteAssignment(Long id) {
        repository.deleteById(id);
    }
}