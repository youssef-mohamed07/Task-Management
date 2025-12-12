package com.taskmanagement.model;

import java.time.LocalDateTime;

/**
 * NormalTask represents a standard task with default behavior.
 */
public class NormalTask extends Task {
    public NormalTask(String title, String description, TaskPriority priority, LocalDateTime dueDate) {
        super(title, description, priority, dueDate, "Normal");
    }
}
