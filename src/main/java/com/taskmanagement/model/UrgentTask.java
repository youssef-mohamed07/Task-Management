package com.taskmanagement.model;

import java.time.LocalDateTime;

/**
 * UrgentTask represents a high-priority task that requires immediate attention.
 */
public class UrgentTask extends Task {
    public UrgentTask(String title, String description, LocalDateTime dueDate) {
        super(title, description, TaskPriority.URGENT, dueDate, "Urgent");
    }
}
