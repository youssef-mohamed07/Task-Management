package com.taskmanagement.patterns.decorator;

import com.taskmanagement.model.Task;

/**
 * Decorator implementation: Adds validation behavior to tasks.
 */
public class ValidationTaskDecorator extends TaskDecorator {

    public ValidationTaskDecorator(Task task) {
        super(task);
    }

    @Override
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Task title cannot be empty");
        }
        if (title.length() > 100) {
            throw new IllegalArgumentException("Task title cannot exceed 100 characters");
        }
        decoratedTask.setTitle(title);
    }

    @Override
    public void setDescription(String description) {
        if (description != null && description.length() > 500) {
            throw new IllegalArgumentException("Task description cannot exceed 500 characters");
        }
        decoratedTask.setDescription(description);
    }

    @Override
    public String getDescription() {
        return decoratedTask.getDescription() + " [Validated]";
    }
}
