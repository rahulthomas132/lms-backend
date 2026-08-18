package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Entity.Assignment;
import com.lms.learning_management_system.Service.AssignmentService;
import com.lms.learning_management_system.dto.AssignmentResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
public class AssignmentController {

    private final AssignmentService service;

    public AssignmentController(
            AssignmentService service) {

        this.service = service;
    }

    @PostMapping
    public AssignmentResponse createAssignment(
            @RequestBody Assignment assignment) {

        Assignment savedAssignment =
                service.createAssignment(assignment);

        return convertToResponse(savedAssignment);
    }

    @GetMapping
    public List<AssignmentResponse> getAllAssignments() {

        return service.getAllAssignments()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public AssignmentResponse getAssignment(
            @PathVariable Long id) {

        Assignment assignment =
                service.getAssignmentById(id);

        return convertToResponse(assignment);
    }

    @PutMapping("/{id}")
    public AssignmentResponse updateAssignment(
            @PathVariable Long id,
            @RequestBody Assignment assignment) {

        Assignment updatedAssignment =
                service.updateAssignment(id, assignment);

        return convertToResponse(updatedAssignment);
    }

    @DeleteMapping("/{id}")
    public String deleteAssignment(
            @PathVariable Long id) {

        service.deleteAssignment(id);

        return "Assignment deleted successfully";
    }

    private AssignmentResponse convertToResponse(
            Assignment assignment) {

        Long courseId = null;
        String courseName = null;

        if (assignment.getCourse() != null) {
            courseId = assignment.getCourse().getId();
            courseName =
                    assignment.getCourse().getCourseName();
        }

        return new AssignmentResponse(
                assignment.getId(),
                assignment.getTitle(),
                assignment.getDescription(),
                courseId,
                courseName
        );
    }
}