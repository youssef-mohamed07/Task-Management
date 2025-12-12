package com.taskmanagement.factory;

import com.taskmanagement.model.*;

import java.time.LocalDateTime;

/**
 * Factory pattern: TaskFactory creates different types of tasks.
 * This centralizes task creation logic and allows for easy extension.
 */
public class TaskFactory {

    public enum TaskType {
        NORMAL,
        URGENT,
        RECURRING,
        BUG,
        FEATURE,
        IMPROVEMENT
    }

    /**
     * Creates a task based on the specified type.
     */
    public static Task createTask(TaskType type, String title, String description,
            TaskPriority priority, LocalDateTime dueDate) {
        return switch (type) {
            case NORMAL -> new NormalTask(title, description, priority, dueDate);
            case URGENT -> new UrgentTask(title, description, dueDate);
            case RECURRING -> new RecurringTask(title, description, priority, dueDate, "Weekly");
            case BUG -> new BugTask(title, description, priority, dueDate, "Medium");
            case FEATURE -> new FeatureTask(title, description, priority, dueDate, "General");
            case IMPROVEMENT -> new ImprovementTask(title, description, priority, dueDate, "Code Quality");
            default -> new NormalTask(title, description, priority, dueDate);
        };
    }

    /**
     * Creates a recurring task with a custom recurrence pattern.
     */
    public static Task createRecurringTask(String title, String description,
            TaskPriority priority, LocalDateTime dueDate,
            String recurrencePattern) {
        return new RecurringTask(title, description, priority, dueDate, recurrencePattern);
    }

    /**
     * Creates a normal task (default factory method).
     */
    public static Task createNormalTask(String title, String description,
            TaskPriority priority, LocalDateTime dueDate) {
        return new NormalTask(title, description, priority, dueDate);
    }

    /**
     * Creates an urgent task (always has URGENT priority).
     */
    public static Task createUrgentTask(String title, String description, LocalDateTime dueDate) {
        return new UrgentTask(title, description, dueDate);
    }

    /**
     * Creates a bug task for tracking software defects.
     */
    public static Task createBugTask(String title, String description, 
            TaskPriority priority, LocalDateTime dueDate, String severity) {
        return new BugTask(title, description, priority, dueDate, severity);
    }

    /**
     * Creates a bug task with component information.
     */
    public static Task createBugTask(String title, String description, 
            TaskPriority priority, LocalDateTime dueDate, String severity, String component) {
        return new BugTask(title, description, priority, dueDate, severity, component);
    }

    /**
     * Creates a feature task for new functionality.
     */
    public static Task createFeatureTask(String title, String description, 
            TaskPriority priority, LocalDateTime dueDate, String featureCategory) {
        return new FeatureTask(title, description, priority, dueDate, featureCategory);
    }

    /**
     * Creates a feature task with story points.
     */
    public static Task createFeatureTask(String title, String description, 
            TaskPriority priority, LocalDateTime dueDate, String featureCategory, int storyPoints) {
        return new FeatureTask(title, description, priority, dueDate, featureCategory, storyPoints);
    }

    /**
     * Creates an improvement task for code quality, performance, or other enhancements.
     */
    public static Task createImprovementTask(String title, String description, 
            TaskPriority priority, LocalDateTime dueDate, String improvementType) {
        return new ImprovementTask(title, description, priority, dueDate, improvementType);
    }

    /**
     * Creates an improvement task with target area specification.
     */
    public static Task createImprovementTask(String title, String description, 
            TaskPriority priority, LocalDateTime dueDate, String improvementType, String targetArea) {
        return new ImprovementTask(title, description, priority, dueDate, improvementType, targetArea);
    }
}
