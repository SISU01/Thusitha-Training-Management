package com.thusitha.backend.exception;

public class DuplicateInstructorException extends RuntimeException {

    public DuplicateInstructorException() {
        super("An instructor with this email already exists");
    }
}