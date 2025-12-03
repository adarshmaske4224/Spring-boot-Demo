package com.example.demo.Exception;

public class EmployeeNotFoundException extends RuntimeException{

    public EmployeeNotFoundException(String message){
        super(message);
        System.out.println("Hello");
    }
}
