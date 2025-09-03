package com.taskmanager.model;

/**
 * Enum representing the status of a task
 */
public enum TaskStatus {
    PENDING("Pending"),
    IN_PROGRESS("In Progress"),
    COMPLETED("Completed");

    private final String displayName;

    TaskStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }

    /**
     * Get TaskStatus from string value
     * @param value the string value
     * @return corresponding TaskStatus or null if not found
     */
    public static TaskStatus fromString(String value) {
        if (value == null) {
            return null;
        }
        
        for (TaskStatus status : TaskStatus.values()) {
            if (status.name().equalsIgnoreCase(value) || 
                status.displayName.equalsIgnoreCase(value)) {
                return status;
            }
        }
        return null;
    }
}
