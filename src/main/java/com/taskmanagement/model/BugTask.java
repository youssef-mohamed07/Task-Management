package com.taskmanagement.model;

import java.time.LocalDateTime;

/**
 * Represents a bug task with severity, component, and reproduction details.
 */
public class BugTask extends Task {
    private String severity;
    private String component;
    private boolean reproducible = true;
    private String stepsToReproduce;
    private String expectedBehavior;
    private String actualBehavior;

    /**
     * Creates a bug task with severity level.
     */
    public BugTask(String title, String description, TaskPriority priority, LocalDateTime dueDate, String severity) {
        super(title, description, priority, dueDate, TaskType.BUG);
        this.severity = severity;
        this.component = "";
    }

    /**
     * Creates a bug task with severity and component.
     */
    public BugTask(String title, String description, TaskPriority priority, LocalDateTime dueDate, String severity, String component) {
        super(title, description, priority, dueDate, TaskType.BUG);
        this.severity = severity;
        this.component = component;
    }

    /**
     * Sets full bug report details.
     */
    public void setBugDetails(String steps, String expected, String actual) {
        this.stepsToReproduce = steps;
        this.expectedBehavior = expected;
        this.actualBehavior = actual;
    }

    /**
     * Generates a formatted bug report.
     */
    public String generateBugReport() {
        StringBuilder report = new StringBuilder();
        report.append("=== BUG REPORT ===\n");
        report.append("Title: ").append(getTitle()).append("\n");
        report.append("Severity: ").append(severity).append("\n");
        report.append("Component: ").append(component).append("\n");
        report.append("Reproducible: ").append(reproducible ? "Yes" : "No").append("\n");
        report.append("\nDescription:\n").append(getDescription()).append("\n");
        
        if (stepsToReproduce != null) {
            report.append("\nSteps to Reproduce:\n").append(stepsToReproduce).append("\n");
        }
        if (expectedBehavior != null) {
            report.append("\nExpected Behavior:\n").append(expectedBehavior).append("\n");
        }
        if (actualBehavior != null) {
            report.append("\nActual Behavior:\n").append(actualBehavior).append("\n");
        }
        
        return report.toString();
    }

    /** Gets the bug severity level. */
    public String getSeverity() { return severity; }

    /** Sets the bug severity level. */
    public void setSeverity(String severity) { this.severity = severity; }

    /** Gets the affected component. */
    public String getComponent() { return component; }

    /** Sets the affected component. */
    public void setComponent(String component) { this.component = component; }

    /** Checks if the bug is reproducible. */
    public boolean isReproducible() { return reproducible; }

    /** Sets whether the bug is reproducible. */
    public void setReproducible(boolean reproducible) { this.reproducible = reproducible; }

    /** Gets the steps to reproduce the bug. */
    public String getStepsToReproduce() { return stepsToReproduce; }

    /** Sets the steps to reproduce the bug. */
    public void setStepsToReproduce(String steps) { this.stepsToReproduce = steps; }

    /** Gets the expected behavior. */
    public String getExpectedBehavior() { return expectedBehavior; }

    /** Sets the expected behavior. */
    public void setExpectedBehavior(String expected) { this.expectedBehavior = expected; }

    /** Gets the actual behavior. */
    public String getActualBehavior() { return actualBehavior; }

    /** Sets the actual behavior. */
    public void setActualBehavior(String actual) { this.actualBehavior = actual; }

    @Override
    public String toString() {
        return "[BUG " + severity.toUpperCase() + "] " + super.toString();
    }
}
