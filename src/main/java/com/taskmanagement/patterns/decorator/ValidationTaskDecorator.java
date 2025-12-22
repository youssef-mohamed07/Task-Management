package com.taskmanagement.patterns.decorator;

import com.taskmanagement.model.Task;

/**
 * Decorator that validates task field values before setting them.
 * Ensures title and description meet length requirements.
 */
public class ValidationTaskDecorator extends TaskDecorator {

    /**
     * Creates a validation decorator wrapping the given task.
     */
    public ValidationTaskDecorator(Task task) {
        super(task);
    }

    /**
     * Sets the title with validation for empty and length constraints.
     */
    @Override
    public void setTitle(String title) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title cannot be empty");
        if (title.length() > 100) throw new IllegalArgumentException("Title too long");
        wrapped.setTitle(title);
    }

    /**
     * Sets the description with length validation.
     */
    @Override
    public void setDescription(String description) {
        if (description != null && description.length() > 500) throw new IllegalArgumentException("Description too long");
        wrapped.setDescription(description);
    }
}
