package com.aasif.Emp_mangement.execption;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundExecption.class)
    public ResponseEntity<Map<String,String>> handleNotFound(ResourceNotFoundExecption ex){
        Map<String,String> response = new HashMap<>();
        response.put("error","not found");
        response.put("message",ex.getMessage());
        return new  ResponseEntity<>(response,HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<Map<String,String>> handleDuplicateEmail(DuplicateEmailException ex){
        Map<String,String> response = new HashMap<>();
        response.put("Error","Conflict");
        response.put("message", ex.getMessage());
        return new ResponseEntity<>(response,HttpStatus.CONFLICT);

    }
}
