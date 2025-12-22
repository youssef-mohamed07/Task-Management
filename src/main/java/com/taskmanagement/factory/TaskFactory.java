package com.taskmanagement.factory;

import com.taskmanagement.model.*;
import java.time.LocalDateTime;

/**
 * Factory for creating different types of tasks.
 * Implements the Factory design pattern.
 */
public class TaskFactory {

    /**
     * Enum defining available task types.
     */
    public enum TaskType { NORMAL, URGENT, RECURRING, BUG, FEATURE, IMPROVEMENT }

    /**
     * Creates a task of the specified type with default settings.
     */
    public static Task create(TaskType type, String title, String description, TaskPriority priority, LocalDateTime dueDate) {
        return switch (type) {
            case NORMAL -> new NormalTask(title, description, priority, dueDate);
            case URGENT -> new UrgentTask(title, description, dueDate);
            case RECURRING -> new RecurringTask(title, description, priority, dueDate, "Weekly");
            case BUG -> new BugTask(title, description, priority, dueDate, "Medium");
            case FEATURE -> new FeatureTask(title, description, priority, dueDate, "General");
            case IMPROVEMENT -> new ImprovementTask(title, description, priority, dueDate, "Code Quality");
        };
    }

    /**
     * Creates a normal task.
     */
    public static NormalTask createNormal(String title, String description, TaskPriority priority, LocalDateTime dueDate) {
        return new NormalTask(title, description, priority, dueDate);
    }

    /**
     * Creates an urgent task with high priority.
     */
    public static UrgentTask createUrgent(String title, String description, LocalDateTime dueDate) {
        return new UrgentTask(title, description, dueDate);
    }

    /**
     * Creates a recurring task with the specified pattern.
     */
    public static RecurringTask createRecurring(String title, String description, TaskPriority priority, LocalDateTime dueDate, String pattern) {
        return new RecurringTask(title, description, priority, dueDate, pattern);
    }

    /**
     * Creates a bug task with severity level.
     */
    public static BugTask createBug(String title, String description, TaskPriority priority, LocalDateTime dueDate, String severity) {
        return new BugTask(title, description, priority, dueDate, severity);
    }

    /**
     * Creates a feature task with category.
     */
    public static FeatureTask createFeature(String title, String description, TaskPriority priority, LocalDateTime dueDate, String category) {
        return new FeatureTask(title, description, priority, dueDate, category);
    }

    /**
     * Creates an improvement task with type.
     */
    public static ImprovementTask createImprovement(String title, String description, TaskPriority priority, LocalDateTime dueDate, String type) {
        return new ImprovementTask(title, description, priority, dueDate, type);
    }
}
