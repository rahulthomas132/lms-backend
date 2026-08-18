package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.QuizQuestion;
import com.lms.learning_management_system.Repository.QuizQuestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizQuestionServiceImpl implements QuizQuestionService {


    private final QuizQuestionRepository repository;


    public QuizQuestionServiceImpl(QuizQuestionRepository repository) {
        this.repository = repository;
    }


    @Override
    public QuizQuestion createQuestion(QuizQuestion question) {

        return repository.save(question);
    }


    @Override
    public List<QuizQuestion> getAllQuestions() {

        return repository.findAll();
    }


    @Override
    public QuizQuestion getQuestionById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found"));
    }


    @Override
    public QuizQuestion updateQuestion(Long id, QuizQuestion question) {

        QuizQuestion existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found"));


        existing.setQuestionText(question.getQuestionText());
        existing.setOptionA(question.getOptionA());
        existing.setOptionB(question.getOptionB());
        existing.setOptionC(question.getOptionC());
        existing.setOptionD(question.getOptionD());
        existing.setCorrectAnswer(question.getCorrectAnswer());
        existing.setQuiz(question.getQuiz());


        return repository.save(existing);
    }


    @Override
    public void deleteQuestion(Long id) {

        repository.deleteById(id);
    }
}