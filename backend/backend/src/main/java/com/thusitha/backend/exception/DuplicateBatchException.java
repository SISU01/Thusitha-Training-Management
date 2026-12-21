package com.thusitha.backend.exception;

public class DuplicateBatchException extends RuntimeException {

    public DuplicateBatchException() {
        super("A batch with this name already exists");
    }
}