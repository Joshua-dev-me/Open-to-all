package com.taskmanager.model;

/**
 * Enum representing the priority of a task
 */
public enum TaskPriority {
    LOW("Low"),
    MEDIUM("Medium"),
    HIGH("High");

    private final String displayName;

    TaskPriority(String displayName) {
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
     * Get TaskPriority from string value
     * @param value the string value
     * @return corresponding TaskPriority or null if not found
     */
    public static TaskPriority fromString(String value) {
        if (value == null) {
            return null;
        }
        
        for (TaskPriority priority : TaskPriority.values()) {
            if (priority.name().equalsIgnoreCase(value) || 
                priority.displayName.equalsIgnoreCase(value)) {
                return priority;
            }
        }
        return null;
    }
}
