package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Service.InstructorService;
import com.lms.learning_management_system.dto.InstructorDashboardResponse;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.lms.learning_management_system.dto.InstructorLessonRequest;
import com.lms.learning_management_system.dto.InstructorLessonResponse;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.lms.learning_management_system.dto.InstructorAssignmentRequest;
import com.lms.learning_management_system.dto.InstructorAssignmentResponse;

import java.util.List;

@RestController
@RequestMapping("/api/instructor")
@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://lms-frontend-nine-ecru.vercel.app"
})
public class InstructorController {

    private final InstructorService instructorService;


    public InstructorController(
            InstructorService instructorService) {

        this.instructorService =
                instructorService;
    }


    // =====================================================
    // INSTRUCTOR DASHBOARD
    // =====================================================

    @GetMapping("/dashboard")
    public InstructorDashboardResponse getDashboard(
            Authentication authentication) {

        return instructorService
                .getDashboard(
                        authentication.getName()
                );
    }

    // =====================================================
// GET COURSE LESSONS
// =====================================================

    @GetMapping("/courses/{courseId}/lessons")
    public List<InstructorLessonResponse> getLessons(
            @PathVariable Long courseId,
            Authentication authentication) {

        return instructorService
                .getLessons(
                        authentication.getName(),
                        courseId
                );
    }
    // =====================================================
// GET COURSE ASSIGNMENTS
// =====================================================

    @GetMapping("/courses/{courseId}/assignments")
    public List<InstructorAssignmentResponse> getAssignments(
            @PathVariable Long courseId,
            Authentication authentication) {

        return instructorService
                .getAssignments(
                        authentication.getName(),
                        courseId
                );
    }


// =====================================================
// CREATE ASSIGNMENT
// =====================================================

    @PostMapping("/courses/{courseId}/assignments")
    public InstructorAssignmentResponse createAssignment(
            @PathVariable Long courseId,
            @RequestBody InstructorAssignmentRequest request,
            Authentication authentication) {

        return instructorService
                .createAssignment(
                        authentication.getName(),
                        courseId,
                        request
                );
    }


// =====================================================
// UPDATE ASSIGNMENT
// =====================================================

    @PutMapping("/assignments/{assignmentId}")
    public InstructorAssignmentResponse updateAssignment(
            @PathVariable Long assignmentId,
            @RequestBody InstructorAssignmentRequest request,
            Authentication authentication) {

        return instructorService
                .updateAssignment(
                        authentication.getName(),
                        assignmentId,
                        request
                );
    }


// =====================================================
// DELETE ASSIGNMENT
// =====================================================

    @DeleteMapping("/assignments/{assignmentId}")
    public String deleteAssignment(
            @PathVariable Long assignmentId,
            Authentication authentication) {

        instructorService
                .deleteAssignment(
                        authentication.getName(),
                        assignmentId
                );


        return "Assignment deleted successfully";
    }


// =====================================================
// CREATE LESSON
// =====================================================

    @PostMapping("/courses/{courseId}/lessons")
    public InstructorLessonResponse createLesson(
            @PathVariable Long courseId,
            @RequestBody InstructorLessonRequest request,
            Authentication authentication) {

        return instructorService
                .createLesson(
                        authentication.getName(),
                        courseId,
                        request
                );
    }


// =====================================================
// UPDATE LESSON
// =====================================================

    @PutMapping("/lessons/{lessonId}")
    public InstructorLessonResponse updateLesson(
            @PathVariable Long lessonId,
            @RequestBody InstructorLessonRequest request,
            Authentication authentication) {

        return instructorService
                .updateLesson(
                        authentication.getName(),
                        lessonId,
                        request
                );
    }


// =====================================================
// DELETE LESSON
// =====================================================

    @DeleteMapping("/lessons/{lessonId}")
    public String deleteLesson(
            @PathVariable Long lessonId,
            Authentication authentication) {

        instructorService
                .deleteLesson(
                        authentication.getName(),
                        lessonId
                );


        return "Lesson deleted successfully";
    }
}