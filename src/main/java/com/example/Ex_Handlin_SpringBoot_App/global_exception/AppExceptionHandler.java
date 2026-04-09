package com.example.Ex_Handlin_SpringBoot_App.global_exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class AppExceptionHandler {
   /* @ExceptionHandler(value = NullPointerException.class)
    public ResponseEntity<String> handleNpException() {
        return new ResponseEntity<>("Some problem occurred", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(value = Exception.class)
    public ResponseEntity<String> handleException() {
        return new ResponseEntity<>("Some problem occurred", HttpStatus.INTERNAL_SERVER_ERROR);
    }*/

    @ExceptionHandler(value = Exception.class)
    public ResponseEntity<ExceptionInformation> handleException(Exception e) {

        ExceptionInformation info = new ExceptionInformation();
        info.setExCode("APP00001");
        info.setExMsgs(e.getMessage());
        info.setDateTime(LocalDateTime.now());

        return new ResponseEntity<>(info, HttpStatus.INTERNAL_SERVER_ERROR);
    }


}
