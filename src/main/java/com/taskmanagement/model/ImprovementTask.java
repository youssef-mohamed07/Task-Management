package com.taskmanagement.model;

import java.time.LocalDateTime;

/**
 * Represents an Improvement task type - for code refactoring, optimization, or quality improvements.
 */
public class ImprovementTask extends Task {
    private String improvementType; // e.g., "Performance", "Code Quality", "Security", "UX"
    private String targetArea;
    private double estimatedImpact; // Percentage improvement expected (0-100)

    public ImprovementTask(String title, String description, TaskPriority priority, 
                           LocalDateTime dueDate, String improvementType) {
        super(title, description, priority, dueDate);
        this.improvementType = improvementType;
        this.targetArea = "";
        this.estimatedImpact = 0.0;
    }

    public ImprovementTask(String title, String description, TaskPriority priority, 
                           LocalDateTime dueDate, String improvementType, String targetArea) {
        super(title, description, priority, dueDate);
        this.improvementType = improvementType;
        this.targetArea = targetArea;
        this.estimatedImpact = 0.0;
    }

    public String getImprovementType() {
        return improvementType;
    }

    public void setImprovementType(String improvementType) {
        this.improvementType = improvementType;
    }

    public String getTargetArea() {
        return targetArea;
    }

    public void setTargetArea(String targetArea) {
        this.targetArea = targetArea;
    }

    public double getEstimatedImpact() {
        return estimatedImpact;
    }

    public void setEstimatedImpact(double estimatedImpact) {
        this.estimatedImpact = Math.max(0, Math.min(100, estimatedImpact));
    }

    public String getTaskType() {
        return "IMPROVEMENT";
    }

    @Override
    public String toString() {
        return String.format("🔧 IMPROVEMENT [%s] %s - Type: %s, Target: %s", 
            getStatus(), getTitle(), improvementType, targetArea);
    }
}
