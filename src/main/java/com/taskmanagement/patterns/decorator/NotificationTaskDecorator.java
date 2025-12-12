package com.taskmanagement.patterns.decorator;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.TaskStatus;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * Decorator implementation: Adds notification behavior for overdue tasks.
 */
public class NotificationTaskDecorator extends TaskDecorator {

    public NotificationTaskDecorator(Task task) {
        super(task);
    }

    @Override
    public String getDescription() {
        String baseDescription = decoratedTask.getDescription();

        if (isOverdue()) {
            long daysOverdue = ChronoUnit.DAYS.between(decoratedTask.getDueDate(), LocalDateTime.now());
            return baseDescription + String.format(" [OVERDUE by %d days!]", daysOverdue);
        } else if (isDueSoon()) {
            long daysUntilDue = ChronoUnit.DAYS.between(LocalDateTime.now(), decoratedTask.getDueDate());
            return baseDescription + String.format(" [Due in %d days]", daysUntilDue);
        }

        return baseDescription;
    }

    private boolean isOverdue() {
        return decoratedTask.getDueDate() != null &&
                decoratedTask.getDueDate().isBefore(LocalDateTime.now()) &&
                decoratedTask.getStatus() != TaskStatus.COMPLETED;
    }

    private boolean isDueSoon() {
        if (decoratedTask.getDueDate() == null)
            return false;
        LocalDateTime threeDaysFromNow = LocalDateTime.now().plusDays(3);
        return decoratedTask.getDueDate().isBefore(threeDaysFromNow) &&
                decoratedTask.getDueDate().isAfter(LocalDateTime.now());
    }
}
