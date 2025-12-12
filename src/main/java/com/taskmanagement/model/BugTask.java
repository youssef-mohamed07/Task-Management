package com.taskmanagement.model;

import java.time.LocalDateTime;

/**
 * Represents a Bug task type - for tracking software bugs and defects.
 */
public class BugTask extends Task {
    private String severity;
    private String component;
    private boolean isReproducible;

    public BugTask(String title, String description, TaskPriority priority, 
                   LocalDateTime dueDate, String severity) {
        super(title, description, priority, dueDate);
        this.severity = severity;
        this.component = "";
        this.isReproducible = true;
    }

    public BugTask(String title, String description, TaskPriority priority, 
                   LocalDateTime dueDate, String severity, String component) {
        super(title, description, priority, dueDate);
        this.severity = severity;
        this.component = component;
        this.isReproducible = true;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getComponent() {
        return component;
    }

    public void setComponent(String component) {
        this.component = component;
    }

    public boolean isReproducible() {
        return isReproducible;
    }

    public void setReproducible(boolean reproducible) {
        isReproducible = reproducible;
    }

    public String getTaskType() {
        return "BUG";
    }

    @Override
    public String toString() {
        return String.format("🐛 BUG [%s] %s - Severity: %s, Component: %s", 
            getStatus(), getTitle(), severity, component);
    }
}
