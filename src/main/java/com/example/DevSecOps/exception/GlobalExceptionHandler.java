package com.example.DevSecOps.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;


@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(FileValidationException.class)
    public ResponseEntity<?> handleFileValidation(
            FileValidationException ex) {


        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(
                    Map.of(
                        "error", ex.getMessage()
                    )
                );
    }
}