package com.example.quizsystem.controller;

import com.example.quizsystem.model.Question;
import com.example.quizsystem.model.Quiz;
import com.example.quizsystem.repository.QuestionRepository;
import com.example.quizsystem.service.QuizService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final QuizService quizService;
    private final QuestionRepository questionRepository;

    public AdminController(QuizService quizService, QuestionRepository questionRepository) {
        this.quizService = quizService;
        this.questionRepository = questionRepository;
    }

    @GetMapping("")
    public String adminHome(Model model) {
        model.addAttribute("quizzes", quizService.getAllQuizzes());
        return "admin/list";
    }

    @GetMapping("/quiz/new")
    public String newQuizForm(Model model) {
        model.addAttribute("quiz", new Quiz());
        return "admin/quiz_form";
    }

    @PostMapping("/quiz")
    public String createQuiz(@ModelAttribute Quiz quiz) {
        quizService.saveQuiz(quiz);
        return "redirect:/admin";
    }

    @GetMapping("/quiz/{id}/questions/new")
    public String newQuestionForm(@PathVariable Long id, Model model) {
        Quiz quiz = quizService.getQuizById(id);
        Question q = new Question();
        q.setQuiz(quiz);
        model.addAttribute("quiz", quiz);
        model.addAttribute("question", q);
        return "admin/question_form";
    }

    @PostMapping("/quiz/{id}/questions")
    public String createQuestion(@PathVariable Long id, @ModelAttribute Question question) {
        Quiz quiz = quizService.getQuizById(id);
        question.setQuiz(quiz);
        questionRepository.save(question);
        return "redirect:/admin";
    }

    @GetMapping("/quiz/{id}/delete")
    public String deleteQuiz(@PathVariable Long id) {
        quizService.deleteById(id);
        return "redirect:/admin";
    }
}
