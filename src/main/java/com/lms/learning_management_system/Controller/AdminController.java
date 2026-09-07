package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Entity.Course;
import com.lms.learning_management_system.Service.AdminService;

import com.lms.learning_management_system.dto.AdminDashboardResponse;
import com.lms.learning_management_system.dto.AdminStudentDetailsResponse;
import com.lms.learning_management_system.dto.AdminStudentResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.lms.learning_management_system.dto.AdminQuizAttemptResponse;
import com.lms.learning_management_system.dto.AdminInstructorResponse;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://lms-frontend-nine-ecru.vercel.app"
})
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/instructors")
    public List<AdminInstructorResponse> getInstructors() {

        return adminService.getInstructors();
    }


    // =====================================================
    // ADMIN DASHBOARD
    // =====================================================

    @GetMapping("/dashboard")
    public AdminDashboardResponse getDashboard() {

        return adminService
                .getDashboardStatistics();
    }
    @GetMapping("/quiz-attempts")
    public List<AdminQuizAttemptResponse> getAllQuizAttempts() {

        return adminService.getAllQuizAttempts();
    }
    // =====================================================
// ASSIGN COURSE TO INSTRUCTOR
// =====================================================

    @PutMapping(
            "/instructors/{instructorId}/courses/{courseId}"
    )
    public String assignCourseToInstructor(
            @PathVariable Long instructorId,
            @PathVariable Long courseId) {

        Course course =
                adminService
                        .assignCourseToInstructor(
                                instructorId,
                                courseId
                        );


        return "Course '" +
                course.getCourseName() +
                "' assigned successfully";
    }

    // =====================================================
// DELETE INSTRUCTOR
// =====================================================

    @DeleteMapping("/instructors/{instructorId}")
    public String deleteInstructor(
            @PathVariable Long instructorId) {

        adminService.deleteInstructor(
                instructorId
        );

        return "Instructor deleted successfully";
    }


    // =====================================================
    // ALL REGISTERED STUDENTS
    // =====================================================

    @GetMapping("/students")
    public List<AdminStudentResponse>
    getAllStudents() {

        return adminService
                .getAllStudents();
    }


    // =====================================================
    // BASIC SINGLE STUDENT
    // =====================================================

    @GetMapping("/students/{id}")
    public AdminStudentResponse getStudentById(
            @PathVariable Long id) {

        return adminService
                .getStudentById(id);
    }


    // =====================================================
    // FULL STUDENT DETAILS
    // =====================================================

    @GetMapping("/students/{id}/details")
    public AdminStudentDetailsResponse
    getStudentDetails(
            @PathVariable Long id) {

        return adminService
                .getStudentDetails(id);
    }
}