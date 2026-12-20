
package com.thusitha.backend.exception;

public class DuplicateCourseCodeException extends RuntimeException {

    public DuplicateCourseCodeException(String code) {
        super("Course code is already registered: " + code);
    }
}
