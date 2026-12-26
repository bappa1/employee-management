package com.bappa.employee_management.exception;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(String email){
        super("No account found for " + email + ". Please sign up.");
    }
}
