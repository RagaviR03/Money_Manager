package com.project.exception;


public class EditTimeExceededException extends RuntimeException {

    public EditTimeExceededException(String message) {
        super(message);
    }
}

