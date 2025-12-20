package com.taskmanagement.model;

import java.time.LocalDateTime;

public class FeatureTask extends Task {
    private String category;
    private int storyPoints;
    private String acceptanceCriteria = "";

    public FeatureTask(String title, String description, TaskPriority priority, LocalDateTime dueDate, String category) {
        super(title, description, priority, dueDate, "Feature");
        this.category = category;
        this.storyPoints = 0;
    }

    public FeatureTask(String title, String description, TaskPriority priority, LocalDateTime dueDate, String category, int storyPoints) {
        super(title, description, priority, dueDate, "Feature");
        this.category = category;
        this.storyPoints = storyPoints;
    }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public int getStoryPoints() { return storyPoints; }
    public void setStoryPoints(int storyPoints) { this.storyPoints = storyPoints; }
    public String getAcceptanceCriteria() { return acceptanceCriteria; }
    public void setAcceptanceCriteria(String acceptanceCriteria) { this.acceptanceCriteria = acceptanceCriteria; }
}
