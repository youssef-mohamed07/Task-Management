package com.taskmanagement.model;

import java.time.LocalDateTime;

/**
 * Represents an improvement task for code quality or process enhancements.
 */
public class ImprovementTask extends Task {
    private String improvementType;
    private String targetArea;
    private double estimatedImpact;

    /**
     * Creates an improvement task with the specified type.
     */
    public ImprovementTask(String title, String description, TaskPriority priority, LocalDateTime dueDate, String improvementType) {
        super(title, description, priority, dueDate, TaskType.IMPROVEMENT);
        this.improvementType = improvementType;
        this.targetArea = "";
        this.estimatedImpact = 0.0;
    }

    /**
     * Creates an improvement task with type and target area.
     */
    public ImprovementTask(String title, String description, TaskPriority priority, LocalDateTime dueDate, String improvementType, String targetArea) {
        super(title, description, priority, dueDate, TaskType.IMPROVEMENT);
        this.improvementType = improvementType;
        this.targetArea = targetArea;
        this.estimatedImpact = 0.0;
    }

    /** Gets the improvement type. */
    public String getImprovementType() { return improvementType; }

    /** Sets the improvement type. */
    public void setImprovementType(String improvementType) { this.improvementType = improvementType; }

    /** Gets the target area for improvement. */
    public String getTargetArea() { return targetArea; }

    /** Sets the target area for improvement. */
    public void setTargetArea(String targetArea) { this.targetArea = targetArea; }

    /** Gets the estimated impact percentage. */
    public double getEstimatedImpact() { return estimatedImpact; }

    /** Sets the estimated impact percentage (0-100). */
    public void setEstimatedImpact(double estimatedImpact) { this.estimatedImpact = Math.max(0, Math.min(100, estimatedImpact)); }

    @Override
    public String toString() {
        return "[IMPROVEMENT " + improvementType + "] " + super.toString();
    }
}
