
package com.example.quizsystem.config;

import com.example.quizsystem.model.Question;
import com.example.quizsystem.model.Quiz;
import com.example.quizsystem.repository.QuizRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(QuizRepository quizRepository) {
        return args -> {
            if (quizRepository.count() == 0) {
                Quiz quiz = new Quiz("Java Basics");

                Question q1 = new Question("What does JVM stand for?",
                        "Java Virtual Machine", "Java Very Much", "Just VM", "None",
                        "A");
                Question q2 = new Question("Which keyword is used to inherit a class in Java?",
                        "implement", "extends", "inherits", "super",
                        "B");
                Question q3 = new Question("Which of these is not a Java primitive type?",
                        "int", "String", "char", "boolean",
                        "B");

                quiz.addQuestion(q1);
                quiz.addQuestion(q2);
                quiz.addQuestion(q3);

                quizRepository.save(quiz);
            }
        };
    }
}
