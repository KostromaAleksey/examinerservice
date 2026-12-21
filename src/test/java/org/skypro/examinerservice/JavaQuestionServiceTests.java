package org.skypro.examinerservice;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.examinerservice.domain.Question;
import org.skypro.examinerservice.service.JavaQuestionService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class JavaQuestionServiceTests {

    @InjectMocks
    JavaQuestionService questionService;

    @Test
    void addQuestionByParameters() {
        Question question = new Question("question", "answer");

        assertThat(questionService.add(question.getQuestion(), question.getAnswer())).isEqualTo(question);

        assertThat(questionService.getAll()).hasSize(1);
    }

    @Test
    void addQuestionByObjectWithDoubles() {
        Question question1 = new Question("question1", "answer1");
        Question question2 = new Question("question2", "answer2");

        assertThat(questionService.add(question1)).isEqualTo(question1);
        assertThat(questionService.add(question2)).isEqualTo(question2);
        assertThat(questionService.add(question1)).isEqualTo(null);

        assertThat(questionService.getAll()).hasSize(2);
    }

    @Test
    void removeExistQuestion() {
        Question question1 = new Question("question1", "answer1");
        Question question2 = new Question("question2", "answer2");

        questionService.add(question1);
        questionService.add(question2);
        assertThat(questionService.remove(question1)).isEqualTo(question1);

        assertThat(questionService.getAll()).hasSize(1);
    }

    @Test
    void removeNotExistQuestion() {
        Question question1 = new Question("question1", "answer1");

        questionService.add(question1);
        questionService.remove(question1);
        assertThat(questionService.remove(question1)).isEqualTo(null);

        assertThat(questionService.getAll()).hasSize(0);
    }

    @Test
    void getRandomQuestion() {
        Question question1 = new Question("question1", "answer1");

        assertThat(questionService.add(question1)).isEqualTo(question1);

        assertThat(questionService.getRandomQuestion()).isInstanceOf(Question.class);
    }

    @Test
    void getRandomQuestionWithEmptyQuestions() {
        assertThrows(IllegalArgumentException.class, () -> questionService.getRandomQuestion());
    }
}
