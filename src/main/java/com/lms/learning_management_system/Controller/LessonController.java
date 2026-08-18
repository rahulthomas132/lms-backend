package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Entity.Lesson;
import com.lms.learning_management_system.Service.LessonService;
import com.lms.learning_management_system.dto.LessonResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lessons")
public class LessonController {

    private final LessonService service;

    public LessonController(LessonService service) {
        this.service = service;
    }

    @PostMapping
    public LessonResponse createLesson(
            @RequestBody Lesson lesson) {

        Lesson savedLesson =
                service.createLesson(lesson);

        return convertToResponse(savedLesson);
    }

    @GetMapping
    public List<LessonResponse> getAllLessons() {

        return service.getAllLessons()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public LessonResponse getLesson(
            @PathVariable Long id) {

        Lesson lesson = service.getLessonById(id);

        return convertToResponse(lesson);
    }

    @PutMapping("/{id}")
    public LessonResponse updateLesson(
            @PathVariable Long id,
            @RequestBody Lesson lesson) {

        Lesson updatedLesson =
                service.updateLesson(id, lesson);

        return convertToResponse(updatedLesson);
    }

    @DeleteMapping("/{id}")
    public String deleteLesson(
            @PathVariable Long id) {

        service.deleteLesson(id);

        return "Lesson Deleted Successfully";
    }

    private LessonResponse convertToResponse(
            Lesson lesson) {

        Long courseId = null;
        String courseName = null;

        if (lesson.getCourse() != null) {
            courseId = lesson.getCourse().getId();
            courseName =
                    lesson.getCourse().getCourseName();
        }

        return new LessonResponse(
                lesson.getId(),
                lesson.getLessonTitle(),
                lesson.getContent(),
                courseId,
                courseName
        );
    }
}