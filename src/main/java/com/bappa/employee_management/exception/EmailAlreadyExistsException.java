package com.bappa.employee_management.exception;

public class EmailAlreadyExistsException extends RuntimeException{
    public EmailAlreadyExistsException(String email) {
        super("An account with email " + email + " already exists");
    }
}
