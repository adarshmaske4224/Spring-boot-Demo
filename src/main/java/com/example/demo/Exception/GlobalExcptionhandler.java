package com.example.demo.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExcptionhandler {

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<Map<String,Object>> HandleNotFoundException(EmployeeNotFoundException employeeNotFoundException){
        Map<String,Object> body = new HashMap<>();
        body.put("Message",employeeNotFoundException.getMessage());
        body.put("Status",404);
        body.put("Timestamp", LocalDate.now());
        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }
}
