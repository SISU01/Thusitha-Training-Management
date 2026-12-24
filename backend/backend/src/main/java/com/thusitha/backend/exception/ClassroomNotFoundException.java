package com.thusitha.backend.exception;

public class ClassroomNotFoundException extends RuntimeException {

    public ClassroomNotFoundException(Long id) {
        super("Classroom not found with ID: " + id);
    }
}