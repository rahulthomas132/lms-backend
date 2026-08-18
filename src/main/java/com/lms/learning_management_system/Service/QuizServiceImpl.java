package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.Quiz;
import com.lms.learning_management_system.Repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizServiceImpl implements QuizService {

    private final QuizRepository repository;


    public QuizServiceImpl(QuizRepository repository) {
        this.repository = repository;
    }


    @Override
    public Quiz createQuiz(Quiz quiz) {
        return repository.save(quiz);
    }


    @Override
    public List<Quiz> getAllQuizzes() {
        return repository.findAll();
    }


    @Override
    public Quiz getQuizById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + id));
    }


    @Override
    public Quiz updateQuiz(Long id, Quiz quiz) {

        Quiz existingQuiz = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + id));


        existingQuiz.setTitle(quiz.getTitle());
        existingQuiz.setDescription(quiz.getDescription());
        existingQuiz.setTotalMarks(quiz.getTotalMarks());
        existingQuiz.setCourse(quiz.getCourse());


        return repository.save(existingQuiz);
    }


    @Override
    public void deleteQuiz(Long id) {

        Quiz quiz = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + id));

        repository.delete(quiz);
    }
}