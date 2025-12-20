package com.taskmanagement.patterns.decorator;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.TaskStatus;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class NotificationTaskDecorator extends TaskDecorator {

    public NotificationTaskDecorator(Task task) {
        super(task);
    }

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

    private boolean isOverdue() {
        return wrapped.getDueDate() != null 
            && wrapped.getDueDate().isBefore(LocalDateTime.now()) 
            && wrapped.getStatus() != TaskStatus.COMPLETED;
    }

    private boolean isDueSoon() {
        return wrapped.getDueDate() != null 
            && wrapped.getDueDate().isAfter(LocalDateTime.now()) 
            && wrapped.getDueDate().isBefore(LocalDateTime.now().plusDays(3));
    }
}
