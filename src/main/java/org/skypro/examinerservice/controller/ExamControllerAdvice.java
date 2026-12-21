package org.skypro.examinerservice.controller;

import org.skypro.examinerservice.exception.ExceededMaximumCountOfQuestionsException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExamControllerAdvice {

    @ExceptionHandler(ExceededMaximumCountOfQuestionsException.class)
    public ResponseEntity<String> handleExceededMaximumCountOfQuestionsException(
            ExceededMaximumCountOfQuestionsException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
