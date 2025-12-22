package com.taskmanagement.model;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * RecurringTask represents a task that repeats periodically.
 */
public class RecurringTask extends Task {
    private String recurrencePattern; // e.g., "Daily", "Weekly", "Monthly"
    private int occurrenceCount;
    private LocalDateTime lastOccurrence;

    public RecurringTask(String title, String description, TaskPriority priority,
            LocalDateTime dueDate, String recurrencePattern) {
        super(title, description, priority, dueDate, TaskType.RECURRING);
        this.recurrencePattern = recurrencePattern;
        this.occurrenceCount = 0;
    }

    /**
     * Creates the next occurrence of this recurring task.
     */
    public RecurringTask createNextOccurrence() {
        LocalDateTime nextDue = calculateNextDueDate();
        RecurringTask next = new RecurringTask(
            getTitle(),
            getDescription(),
            getPriority(),
            nextDue,
            recurrencePattern
        );
        next.occurrenceCount = this.occurrenceCount + 1;
        this.lastOccurrence = LocalDateTime.now();
        return next;
    }

    /**
     * Calculates the next due date based on recurrence pattern.
     */
    private LocalDateTime calculateNextDueDate() {
        LocalDateTime base = getDueDate() != null ? getDueDate() : LocalDateTime.now();
        return switch (recurrencePattern.toLowerCase()) {
            case "daily" -> base.plusDays(1);
            case "weekly" -> base.plusWeeks(1);
            case "monthly" -> base.plusMonths(1);
            case "yearly" -> base.plusYears(1);
            default -> base.plusWeeks(1);
        };
    }

    /**
     * Checks if it's time for the next occurrence.
     */
    public boolean isDueForNextOccurrence() {
        if (getStatus() != TaskStatus.COMPLETED) return false;
        return lastOccurrence == null || 
               ChronoUnit.HOURS.between(lastOccurrence, LocalDateTime.now()) >= 1;
    }

    /** Gets the recurrence pattern (Daily, Weekly, Monthly, Yearly). */
    public String getRecurrencePattern() {
        return recurrencePattern;
    }

    /** Sets the recurrence pattern. */
    public void setRecurrencePattern(String recurrencePattern) {
        this.recurrencePattern = recurrencePattern;
    }

    /** Gets the number of times this task has occurred. */
    public int getOccurrenceCount() {
        return occurrenceCount;
    }

    @Override
    public String toString() {
        return "[RECURRING " + recurrencePattern + " #" + occurrenceCount + "] " + super.toString();
    }
}
