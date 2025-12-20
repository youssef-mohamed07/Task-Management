package com.taskmanagement.factory;

import com.taskmanagement.model.*;
import java.time.LocalDateTime;

public class TaskFactory {

    public enum TaskType { NORMAL, URGENT, RECURRING, BUG, FEATURE, IMPROVEMENT }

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

    public static NormalTask createNormal(String title, String description, TaskPriority priority, LocalDateTime dueDate) {
        return new NormalTask(title, description, priority, dueDate);
    }

    public static UrgentTask createUrgent(String title, String description, LocalDateTime dueDate) {
        return new UrgentTask(title, description, dueDate);
    }

    public static RecurringTask createRecurring(String title, String description, TaskPriority priority, LocalDateTime dueDate, String pattern) {
        return new RecurringTask(title, description, priority, dueDate, pattern);
    }

    public static BugTask createBug(String title, String description, TaskPriority priority, LocalDateTime dueDate, String severity) {
        return new BugTask(title, description, priority, dueDate, severity);
    }

    public static FeatureTask createFeature(String title, String description, TaskPriority priority, LocalDateTime dueDate, String category) {
        return new FeatureTask(title, description, priority, dueDate, category);
    }

    public static ImprovementTask createImprovement(String title, String description, TaskPriority priority, LocalDateTime dueDate, String type) {
        return new ImprovementTask(title, description, priority, dueDate, type);
    }
}
