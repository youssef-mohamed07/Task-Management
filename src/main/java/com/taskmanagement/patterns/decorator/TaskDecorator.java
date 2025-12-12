package com.taskmanagement.patterns.decorator;

import com.taskmanagement.model.*;
import java.time.LocalDateTime;

/**
 * Decorator pattern: Base decorator for tasks.
 * Allows adding additional behaviors to tasks dynamically.
 */
public abstract class TaskDecorator extends Task {
    protected Task decoratedTask;

    public TaskDecorator(Task task) {
        super(task.getTitle(), task.getDescription(), task.getPriority(), task.getDueDate());
        this.decoratedTask = task;
        this.setId(task.getId());
        this.setStatus(task.getStatus());
        this.setCreatedDate(task.getCreatedDate());
        this.setType(task.getType());
    }

    @Override
    public String getId() {
        return decoratedTask.getId();
    }

    @Override
    public String getTitle() {
        return decoratedTask.getTitle();
    }

    @Override
    public String getDescription() {
        return decoratedTask.getDescription();
    }

    @Override
    public TaskStatus getStatus() {
        return decoratedTask.getStatus();
    }

    @Override
    public TaskPriority getPriority() {
        return decoratedTask.getPriority();
    }

    @Override
    public LocalDateTime getDueDate() {
        return decoratedTask.getDueDate();
    }

    @Override
    public String getType() {
        return decoratedTask.getType();
    }
}
