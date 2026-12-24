package com.thusitha.backend.exception;

public class DuplicateClassroomException extends RuntimeException {

    public DuplicateClassroomException() {
        super("A classroom with this room code already exists");
    }
}