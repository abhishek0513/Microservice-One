package com.example.question_service.DAO;


import com.example.question_service.models.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDAO extends JpaRepository<Question, Integer> {
    List<Question>findByCategoryIgnoreCase(String category);

    @Query(value = "SELECT q.id from question q Where q.category = ?1 ORDER BY RANDOM() LIMIT ?2", nativeQuery = true)
    List<Integer> findRandQuestionByCategory(String category, int numQ);

}
