package com.example.quizsystem.controller;

import com.example.quizsystem.model.Question;
import com.example.quizsystem.model.Quiz;
import com.example.quizsystem.service.QuizService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
@RequestMapping("/quiz")
public class QuizWebController {
    private final QuizService quizService;
    public QuizWebController(QuizService quizService) { this.quizService = quizService; }

    @GetMapping("/{id}")
    public String quiz(@PathVariable Long id, Model model) {
        model.addAttribute("quiz", quizService.getQuizById(id));
        return "quiz";
    }

    @PostMapping("/{id}/submit")
    public String submitQuiz(@PathVariable Long id,
                             @RequestParam Map<String, String> params,
                             Model model) {

        Quiz quiz = quizService.getQuizById(id);
        int score = 0;
        for (Question q : quiz.getQuestions()) {
            String userAnswer = params.get("q" + q.getId());
            if (userAnswer != null && userAnswer.equalsIgnoreCase(q.getCorrectAnswer())) {
                score++;
            }
        }

        model.addAttribute("score", score);
        model.addAttribute("total", quiz.getQuestions().size());
        return "result";
    }
}
