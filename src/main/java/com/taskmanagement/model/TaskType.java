package com.taskmanagement.model;

/**
 * Enum for task types - type-safe instead of String.
 */
public enum TaskType {
    NORMAL("Normal"),
    URGENT("Urgent"),
    RECURRING("Recurring"),
    BUG("Bug"),
    FEATURE("Feature"),
    IMPROVEMENT("Improvement");

    private final String displayName;

    TaskType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static TaskType fromString(String text) {
        for (TaskType type : TaskType.values()) {
            if (type.displayName.equalsIgnoreCase(text) || type.name().equalsIgnoreCase(text)) {
                return type;
            }
        }
        return NORMAL;
    }
}
