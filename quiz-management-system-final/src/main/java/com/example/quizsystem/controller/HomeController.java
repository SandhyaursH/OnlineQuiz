package com.example.quizsystem.controller;

import com.example.quizsystem.service.QuizService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    private final QuizService quizService;
    public HomeController(QuizService quizService) { this.quizService = quizService; }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("quizzes", quizService.getAllQuizzes());
        return "index";
    }
}
