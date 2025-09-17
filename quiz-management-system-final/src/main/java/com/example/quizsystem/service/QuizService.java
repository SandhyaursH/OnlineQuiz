package com.example.quizsystem.service;

import com.example.quizsystem.model.Quiz;
import com.example.quizsystem.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizService {
    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) { this.quizRepository = quizRepository; }

    public List<Quiz> getAllQuizzes() { return quizRepository.findAll(); }
    public Quiz saveQuiz(Quiz quiz) { return quizRepository.save(quiz); }
    public Quiz getQuizById(Long id) { return quizRepository.findById(id).orElseThrow(() -> new RuntimeException("Quiz not found")); }
    public void deleteById(Long id) { quizRepository.deleteById(id); }
}
