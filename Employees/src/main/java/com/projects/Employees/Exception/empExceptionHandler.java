package com.projects.Employees.Exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class empExceptionHandler {
    @ExceptionHandler(InvalideException.class)
    public ResponseEntity<String> handleInvalidBookData(InvalideException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }
}
