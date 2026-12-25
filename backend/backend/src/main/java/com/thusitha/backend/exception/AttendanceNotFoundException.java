package com.thusitha.backend.exception;

public class AttendanceNotFoundException extends RuntimeException {

    public AttendanceNotFoundException(Long id) {
        super("Attendance record not found with ID: " + id);
    }
}