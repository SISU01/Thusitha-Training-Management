package com.thusitha.backend.exception;

public class BatchNotFoundException extends RuntimeException {

    public BatchNotFoundException(Long id) {
        super("Batch not found with ID: " + id);
    }
}