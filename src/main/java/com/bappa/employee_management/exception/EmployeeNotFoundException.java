package com.bappa.employee_management.exception;

import org.springframework.http.HttpStatus;

public class EmployeeNotFoundException extends RuntimeException{
    public EmployeeNotFoundException(HttpStatus notFound, String message){
        super(message);
    }
}
