package com.thusitha.backend.exception;

public class DuplicateAttendanceException extends RuntimeException {

    public DuplicateAttendanceException() {
        super("Attendance has already been marked for this student and session");
    }
}