package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Service.LessonProgressService;
import com.lms.learning_management_system.dto.LessonProgressResponse;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lesson-progress")
public class LessonProgressController {

    private final LessonProgressService progressService;

    public LessonProgressController(
            LessonProgressService progressService) {

        this.progressService = progressService;
    }

    @GetMapping("/me")
    public List<Long> getMyCompletedLessons(
            Authentication authentication) {

        return progressService.getCompletedLessonIds(
                authentication.getName()
        );
    }

    @PostMapping("/{lessonId}/complete")
    public LessonProgressResponse completeLesson(
            @PathVariable Long lessonId,
            Authentication authentication) {

        return progressService.completeLesson(
                lessonId,
                authentication.getName()
        );
    }
}