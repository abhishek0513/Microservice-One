package com.example.question_service.Controller;
import com.example.question_service.Service.QuestionService;
import com.example.question_service.models.Question;
import com.example.question_service.models.QuestionWrapper;
import com.example.question_service.models.Responses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {
    @Autowired
    QuestionService questionService;

    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions() {
        return questionService.getAllQuestions();
    }

    @GetMapping("category/{category}")
    public List<Question> getQuestionsByCategory(@PathVariable String category) {

        return questionService.getQuestionByCategory(category);
    }

    @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question) {
        return questionService.addQuestion(question);
    }

    //generate
    @GetMapping("generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String categoryName, @RequestParam Integer numQuestions) {

        return questionService.getQuestionForQuiz(categoryName, numQuestions);
    }

    //getQuestion (questionId)
    @PostMapping("getQuestion")
    public ResponseEntity<List<QuestionWrapper>> getQuestionFromId(@RequestBody List<Integer> questionId) {
        return questionService.getQuestionFromId(questionId);
    }
    //get score
    @PostMapping("getScore")
    public ResponseEntity<Integer>getScore(@RequestBody List<Responses>responses){
        return questionService.getScore(responses);
    }

}
