package com.taskmanagement.model;

import java.time.LocalDateTime;

/**
 * RecurringTask represents a task that repeats periodically.
 */
public class RecurringTask extends Task {
    private String recurrencePattern; // e.g., "Daily", "Weekly", "Monthly"

    public RecurringTask(String title, String description, TaskPriority priority,
            LocalDateTime dueDate, String recurrencePattern) {
        super(title, description, priority, dueDate, "Recurring");
        this.recurrencePattern = recurrencePattern;
    }

    public String getRecurrencePattern() {
        return recurrencePattern;
    }

    public void setRecurrencePattern(String recurrencePattern) {
        this.recurrencePattern = recurrencePattern;
    }
}
