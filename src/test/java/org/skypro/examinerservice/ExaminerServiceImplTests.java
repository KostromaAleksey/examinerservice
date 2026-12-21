package org.skypro.examinerservice;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.examinerservice.domain.Question;
import org.skypro.examinerservice.exception.ExceededMaximumCountOfQuestionsException;
import org.skypro.examinerservice.service.ExaminerServiceImpl;
import org.skypro.examinerservice.service.JavaQuestionService;

import java.util.Collections;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class ExaminerServiceImplTests {

    @Mock
    JavaQuestionService questionService;

    @InjectMocks
    ExaminerServiceImpl examinerService;

    @Test
    void whenQuestionsIsNull_ThenGetQuestionsReturnsException() {
        Mockito.doReturn(null).when(questionService).getAll();

        assertThrows(NullPointerException.class,
                () -> examinerService.getQuestions(1));
    }

    @Test
    void whenQuestionsIsEmpty_ThenGetQuestionsGreaterZeroReturnsException() {
        Mockito.doReturn(Collections.EMPTY_SET).when(questionService).getAll();

        assertThrows(ExceededMaximumCountOfQuestionsException.class,
                () -> examinerService.getQuestions(1));
    }

    @Test
    void whenQuestionsNotEmpty_ThenGetQuestionsReturnsTwoUniqueQuestions() {
        Question question1 = new Question("q1", "a1");
        Question question2 = new Question("q2", "a2");
        Question question3 = new Question("q3", "a3");

        Mockito.doReturn(Set.of(question1, question2, question3)).when(questionService).getAll();

        Mockito.doReturn(question1, question1, question2).when(questionService).getRandomQuestion();

        assertThat(examinerService.getQuestions(2)).hasSize(2).containsOnlyOnce(question1, question2);

        Mockito.verify(questionService, Mockito.times(3)).getRandomQuestion();
    }

    @Test
    void whenQuestionsNotEmpty_ThenGetQuestionsZeroReturnsEmpty() {
        Question question1 = new Question("q1", "a1");

        Mockito.doReturn(Set.of(question1)).when(questionService).getAll();

        assertThat(examinerService.getQuestions(0)).isEmpty();

        Mockito.verify(questionService, Mockito.never()).getRandomQuestion();
    }
}
