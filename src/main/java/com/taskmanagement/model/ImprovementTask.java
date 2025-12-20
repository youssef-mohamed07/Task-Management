package com.taskmanagement.model;

import java.time.LocalDateTime;

public class ImprovementTask extends Task {
    private String improvementType;
    private String targetArea;
    private double estimatedImpact;

    public ImprovementTask(String title, String description, TaskPriority priority, LocalDateTime dueDate, String improvementType) {
        super(title, description, priority, dueDate, "Improvement");
        this.improvementType = improvementType;
        this.targetArea = "";
        this.estimatedImpact = 0.0;
    }

    public ImprovementTask(String title, String description, TaskPriority priority, LocalDateTime dueDate, String improvementType, String targetArea) {
        super(title, description, priority, dueDate, "Improvement");
        this.improvementType = improvementType;
        this.targetArea = targetArea;
        this.estimatedImpact = 0.0;
    }

    public String getImprovementType() { return improvementType; }
    public void setImprovementType(String improvementType) { this.improvementType = improvementType; }
    public String getTargetArea() { return targetArea; }
    public void setTargetArea(String targetArea) { this.targetArea = targetArea; }
    public double getEstimatedImpact() { return estimatedImpact; }
    public void setEstimatedImpact(double estimatedImpact) { this.estimatedImpact = Math.max(0, Math.min(100, estimatedImpact)); }
}
