package org.skypro.examinerservice.service;

import org.skypro.examinerservice.domain.Question;
import org.skypro.examinerservice.exception.ExceededMaximumCountOfQuestionsException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

@Service
public class ExaminerServiceImpl implements ExaminerService {

    private final QuestionService questionService;

    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        if (amount > questionService.getAll().size()) {
            throw new ExceededMaximumCountOfQuestionsException();
        }
        Set<Question> questions = new LinkedHashSet<>();
        while (questions.size() < amount) {
            questions.add(questionService.getRandomQuestion());
        }
        return questions;
    }
}
