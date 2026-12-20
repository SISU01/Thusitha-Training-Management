
package com.thusitha.backend.exception;

public class DuplicateEnrollmentException extends RuntimeException {

    public DuplicateEnrollmentException() {
        super("This student is already enrolled in this course");
    }
}
