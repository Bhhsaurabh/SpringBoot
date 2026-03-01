package com.exampledemo.demo;

public class EmployeeNotFound extends RuntimeException{
    EmployeeNotFound(String message){
        super(message);
    }
}
