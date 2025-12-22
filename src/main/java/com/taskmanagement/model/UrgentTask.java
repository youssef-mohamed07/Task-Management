package com.taskmanagement.model;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * UrgentTask represents a high-priority task that requires immediate attention.
 * Includes escalation logic and deadline tracking.
 */
public class UrgentTask extends Task {
    private boolean escalated;
    private String escalationReason;
    private int reminderCount;
    private static final int MAX_REMINDERS = 5;

    public UrgentTask(String title, String description, LocalDateTime dueDate) {
        super(title, description, TaskPriority.URGENT, dueDate, TaskType.URGENT);
        this.escalated = false;
        this.reminderCount = 0;
    }

    /**
     * Checks if the task is overdue.
     */
    public boolean isOverdue() {
        return getDueDate() != null && 
               LocalDateTime.now().isAfter(getDueDate()) && 
               getStatus() != TaskStatus.COMPLETED;
    }

    /**
     * Gets hours remaining until due date.
     */
    public long getHoursRemaining() {
        if (getDueDate() == null) return Long.MAX_VALUE;
        return ChronoUnit.HOURS.between(LocalDateTime.now(), getDueDate());
    }

    /**
     * Escalates the task with a reason.
     */
    public void escalate(String reason) {
        this.escalated = true;
        this.escalationReason = reason;
    }

    /**
     * Sends a reminder (tracks count to avoid spam).
     */
    public boolean sendReminder() {
        if (reminderCount >= MAX_REMINDERS) {
            return false;
        }
        reminderCount++;
        return true;
    }

    /**
     * Checks if task needs immediate attention (due within 2 hours).
     */
    public boolean needsImmediateAttention() {
        return getHoursRemaining() <= 2 && getStatus() != TaskStatus.COMPLETED;
    }

    /** Checks if the task has been escalated. */
    public boolean isEscalated() {
        return escalated;
    }

    /** Gets the reason for escalation. */
    public String getEscalationReason() {
        return escalationReason;
    }

    /** Gets the number of reminders sent. */
    public int getReminderCount() {
        return reminderCount;
    }

    @Override
    public String toString() {
        String base = super.toString();
        if (escalated) {
            return "[ESCALATED] " + base;
        }
        if (isOverdue()) {
            return "[OVERDUE] " + base;
        }
        return "[URGENT] " + base;
    }
}
