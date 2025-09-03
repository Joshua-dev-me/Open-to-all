package com.taskmanager.service;

/**
 * Exception thrown when a service operation fails
 */
public class TaskServiceException extends Exception {
    
    public TaskServiceException(String message) {
        super(message);
    }
    
    public TaskServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
