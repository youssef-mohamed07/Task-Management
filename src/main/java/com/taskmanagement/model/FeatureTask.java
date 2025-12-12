package com.taskmanagement.model;

import java.time.LocalDateTime;

/**
 * Represents a Feature task type - for implementing new features or enhancements.
 */
public class FeatureTask extends Task {
    private String featureCategory;
    private int storyPoints;
    private String acceptanceCriteria;

    public FeatureTask(String title, String description, TaskPriority priority, 
                       LocalDateTime dueDate, String featureCategory) {
        super(title, description, priority, dueDate);
        this.featureCategory = featureCategory;
        this.storyPoints = 0;
        this.acceptanceCriteria = "";
    }

    public FeatureTask(String title, String description, TaskPriority priority, 
                       LocalDateTime dueDate, String featureCategory, int storyPoints) {
        super(title, description, priority, dueDate);
        this.featureCategory = featureCategory;
        this.storyPoints = storyPoints;
        this.acceptanceCriteria = "";
    }

    public String getFeatureCategory() {
        return featureCategory;
    }

    public void setFeatureCategory(String featureCategory) {
        this.featureCategory = featureCategory;
    }

    public int getStoryPoints() {
        return storyPoints;
    }

    public void setStoryPoints(int storyPoints) {
        this.storyPoints = storyPoints;
    }

    public String getAcceptanceCriteria() {
        return acceptanceCriteria;
    }

    public void setAcceptanceCriteria(String acceptanceCriteria) {
        this.acceptanceCriteria = acceptanceCriteria;
    }

    public String getTaskType() {
        return "FEATURE";
    }

    @Override
    public String toString() {
        return String.format("✨ FEATURE [%s] %s - Category: %s, Story Points: %d", 
            getStatus(), getTitle(), featureCategory, storyPoints);
    }
}
