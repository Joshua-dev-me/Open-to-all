package com.taskmanager.service;

/**
 * Exception thrown when task validation fails
 */
public class TaskValidationException extends Exception {
    
    public TaskValidationException(String message) {
        super(message);
    }
    
    public TaskValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}
