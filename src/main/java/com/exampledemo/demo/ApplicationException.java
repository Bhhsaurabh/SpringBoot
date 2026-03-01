package com.exampledemo.demo;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApplicationException {
    @ExceptionHandler(EmployeeNotFound.class)
    public String handleException(EmployeeNotFound e){
        return e.getMessage();
    }
    @ExceptionHandler(Exception.class)
    public String handleException1(Exception e){
        return e.getMessage();
    }
}
