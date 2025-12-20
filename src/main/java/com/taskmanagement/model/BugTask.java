package com.taskmanagement.model;

import java.time.LocalDateTime;

public class BugTask extends Task {
    private String severity;
    private String component;
    private boolean reproducible = true;

    public BugTask(String title, String description, TaskPriority priority, LocalDateTime dueDate, String severity) {
        super(title, description, priority, dueDate, "Bug");
        this.severity = severity;
        this.component = "";
    }

    public BugTask(String title, String description, TaskPriority priority, LocalDateTime dueDate, String severity, String component) {
        super(title, description, priority, dueDate, "Bug");
        this.severity = severity;
        this.component = component;
    }

    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }
    public String getComponent() { return component; }
    public void setComponent(String component) { this.component = component; }
    public boolean isReproducible() { return reproducible; }
    public void setReproducible(boolean reproducible) { this.reproducible = reproducible; }
}
