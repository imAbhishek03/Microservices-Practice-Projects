package com.quiz.controller;

import com.quiz.client.QuestionClient;
import com.quiz.entity.Quiz;
import com.quiz.service.QuizService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    private QuizService quizService;

    private QuestionClient questionClient;

    //dependency injection
    public QuizController(QuizService quizService, QuestionClient questionClient) {
        this.quizService = quizService;
        this.questionClient = questionClient;
    }

    @PostMapping
    public Quiz create(@RequestBody Quiz quiz){
        return quizService.add(quiz);
    }

    @GetMapping
    public List<Quiz> get(){
        List<Quiz> quizzes = quizService.get();

        List<Quiz> newQuizList = quizzes
                .stream()
                .map(quiz -> {
                    quiz.setQuestions(questionClient.getQuestionsOfQuiz(quiz.getId()));
                    return quiz;
                })
                .collect(Collectors.toList());

        return newQuizList;
    }

    @GetMapping("/{id}")
    public Quiz getById(@PathVariable Long id){

        Quiz quiz = quizService.getById(id);
        quiz.setQuestions(questionClient.getQuestionsOfQuiz(quiz.getId()));

        return quiz;
    }
}
