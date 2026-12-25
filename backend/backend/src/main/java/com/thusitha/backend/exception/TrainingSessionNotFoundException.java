package com.thusitha.backend.exception;

public class TrainingSessionNotFoundException extends RuntimeException {

    public TrainingSessionNotFoundException(Long id) {
        super("Training session not found with ID: " + id);
    }
}