package com.thusitha.backend.exception;

public class InstructorNotFoundException extends RuntimeException {

    public InstructorNotFoundException(Long id) {
        super("Instructor not found with ID: " + id);
    }
}
