package com.taskmanagement.model;

import java.time.LocalDateTime;

/**
 * Represents a feature task with category, story points, and acceptance criteria.
 */
public class FeatureTask extends Task {
    private String category;
    private int storyPoints;
    private String acceptanceCriteria = "";

    /**
     * Creates a feature task with the specified details.
     */
    public FeatureTask(String title, String description, TaskPriority priority, LocalDateTime dueDate, String category) {
        super(title, description, priority, dueDate, TaskType.FEATURE);
        this.category = category;
        this.storyPoints = 0;
    }

    /**
     * Creates a feature task with story points.
     */
    public FeatureTask(String title, String description, TaskPriority priority, LocalDateTime dueDate, String category, int storyPoints) {
        super(title, description, priority, dueDate, TaskType.FEATURE);
        this.category = category;
        this.storyPoints = storyPoints;
    }

    /** Gets the feature category. */
    public String getCategory() { return category; }

    /** Sets the feature category. */
    public void setCategory(String category) { this.category = category; }

    /** Gets the story points estimate. */
    public int getStoryPoints() { return storyPoints; }

    /** Sets the story points estimate. */
    public void setStoryPoints(int storyPoints) { this.storyPoints = storyPoints; }

    /** Gets the acceptance criteria. */
    public String getAcceptanceCriteria() { return acceptanceCriteria; }

    /** Sets the acceptance criteria. */
    public void setAcceptanceCriteria(String acceptanceCriteria) { this.acceptanceCriteria = acceptanceCriteria; }

    @Override
    public String toString() {
        return "[FEATURE " + storyPoints + " pts] " + super.toString();
    }
}
