package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.Lesson;
import com.lms.learning_management_system.Repository.LessonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LessonService {

    private final LessonRepository repository;

    public LessonService(LessonRepository repository) {
        this.repository = repository;
    }

    public Lesson createLesson(Lesson lesson) {
        return repository.save(lesson);
    }

    public List<Lesson> getAllLessons() {
        return repository.findAll();
    }

    public Lesson getLessonById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public Lesson updateLesson(Long id, Lesson lesson) {

        Lesson existing = repository.findById(id).orElseThrow();

        existing.setLessonTitle(lesson.getLessonTitle());
        existing.setContent(lesson.getContent());
        existing.setCourse(lesson.getCourse());

        return repository.save(existing);
    }

    public void deleteLesson(Long id) {
        repository.deleteById(id);
    }
}