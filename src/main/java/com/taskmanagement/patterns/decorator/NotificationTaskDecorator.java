package com.taskmanagement.patterns.decorator;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.TaskStatus;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * Decorator that adds due date notifications to task descriptions.
 * Appends overdue or due-soon warnings to the description.
 */
public class NotificationTaskDecorator extends TaskDecorator {

    /**
     * Creates a notification decorator wrapping the given task.
     */
    public NotificationTaskDecorator(Task task) {
        super(task);
    }

    /**
     * Gets the description with due date warnings appended if applicable.
     */
    @Override
    public String getDescription() {
        String desc = wrapped.getDescription();
        if (isOverdue()) {
            return desc + " [OVERDUE by " + ChronoUnit.DAYS.between(wrapped.getDueDate(), LocalDateTime.now()) + " days]";
        }
        if (isDueSoon()) {
            return desc + " [Due in " + ChronoUnit.DAYS.between(LocalDateTime.now(), wrapped.getDueDate()) + " days]";
        }
        return desc;
    }

    /**
     * Checks if the task is past its due date and not completed.
     */
    private boolean isOverdue() {
        return wrapped.getDueDate() != null 
            && wrapped.getDueDate().isBefore(LocalDateTime.now()) 
            && wrapped.getStatus() != TaskStatus.COMPLETED;
    }

    /**
     * Checks if the task is due within the next 3 days.
     */
    private boolean isDueSoon() {
        return wrapped.getDueDate() != null 
            && wrapped.getDueDate().isAfter(LocalDateTime.now()) 
            && wrapped.getDueDate().isBefore(LocalDateTime.now().plusDays(3));
    }
}
