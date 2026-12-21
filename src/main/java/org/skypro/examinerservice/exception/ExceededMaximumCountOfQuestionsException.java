package org.skypro.examinerservice.exception;

public class ExceededMaximumCountOfQuestionsException extends RuntimeException {

    public ExceededMaximumCountOfQuestionsException() {
        super("Запрошено больше вопросов, чем есть в сервисе!");
    }
}
