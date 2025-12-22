package com.taskmanagement.model;

import java.time.LocalDateTime;

/**
 * NormalTask represents a standard task with default behavior.
 * Adds validation and default settings specific to normal tasks.
 */
public class NormalTask extends Task {
    private boolean isTemplate;
    private String category;

    public NormalTask(String title, String description, TaskPriority priority, LocalDateTime dueDate) {
        super(title, description, priority, dueDate, TaskType.NORMAL);
        this.isTemplate = false;
        this.category = "General";
    }

    public NormalTask(String title, String description, TaskPriority priority, LocalDateTime dueDate, String category) {
        super(title, description, priority, dueDate, TaskType.NORMAL);
        this.isTemplate = false;
        this.category = category;
    }

    /**
     * Creates a copy of this task as a template.
     */
    public NormalTask createTemplate() {
        NormalTask template = new NormalTask(
            "[Template] " + getTitle(),
            getDescription(),
            getPriority(),
            null
        );
        template.isTemplate = true;
        template.category = this.category;
        return template;
    }

    /**
     * Creates a new task from this template.
     */
    public NormalTask createFromTemplate(LocalDateTime dueDate) {
        if (!isTemplate) {
            throw new IllegalStateException("This task is not a template");
        }
        return new NormalTask(
            getTitle().replace("[Template] ", ""),
            getDescription(),
            getPriority(),
            dueDate,
            this.category
        );
    }

    /** Checks if this task is a template. */
    public boolean isTemplate() {
        return isTemplate;
    }

    /** Gets the task category. */
    public String getCategory() {
        return category;
    }

    /** Sets the task category. */
    public void setCategory(String category) {
        this.category = category;
    }
}
