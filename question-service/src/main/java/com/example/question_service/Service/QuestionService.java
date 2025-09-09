package com.example.question_service.Service;


import com.example.question_service.DAO.QuestionDAO;
import com.example.question_service.models.Question;
import com.example.question_service.models.QuestionWrapper;
import com.example.question_service.models.Responses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class QuestionService {
    @Autowired
    QuestionDAO questionDAO;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questionDAO.findAll(), HttpStatus.OK);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public List<Question> getQuestionByCategory(String category) {
        return questionDAO.findByCategoryIgnoreCase(category);
    }

    public ResponseEntity<String> addQuestion(Question question) {
        questionDAO.save(question);
        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<Integer>> getQuestionForQuiz(String categoryName, Integer numQuestions) {
        List<Integer> questions = questionDAO.findRandQuestionByCategory(categoryName, numQuestions);
        return new ResponseEntity<>(questions, HttpStatus.OK);
     }

    public ResponseEntity<List<QuestionWrapper>> getQuestionFromId(List<Integer> questionId) {
        List<QuestionWrapper>wrappers = new ArrayList<>();
        List<Question>questions = new ArrayList<>();
        for(Integer id : questionId){
            questions.add(questionDAO.findById(id).get());
        }

        for(Question question : questions){
            QuestionWrapper questionWrapper = new QuestionWrapper();
            questionWrapper.setId(question.getId());
            questionWrapper.setQuestionTitle(question.getQuestionTitle());
            questionWrapper.setOption1(question.getOption1());
            questionWrapper.setOption2(question.getOption2());
            questionWrapper.setOption3(question.getOption3());
            questionWrapper.setOption4(question.getOption4());
            wrappers.add(questionWrapper);
        }

        return new ResponseEntity<>(wrappers, HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Responses> responses) {
//
//        Optional<Quiz> quiz = quizDAO.findById(id);
//        List<Question> questions = quiz.get().getQuestions();
        // Prepare a lookup map: questionId -> Question
//        Map<Integer, Question> questionMap = questions.stream()
//                .collect(Collectors.toMap(Question::getId, q -> q));

        int correct = 0;
        for (Responses r : responses) {
            Question q = questionDAO.findById(r.getId()).get();
            if (r.getSelected() != null && q.getRightAnswer() != null && r.getSelected().trim().equalsIgnoreCase(q.getRightAnswer().trim())) {
                correct++;
            }
        }
        return new ResponseEntity<>(correct, HttpStatus.OK);
    }
}
