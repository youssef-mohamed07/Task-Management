package com.taskmanagement.patterns.decorator;

import com.taskmanagement.model.Task;

public class ValidationTaskDecorator extends TaskDecorator {

    public ValidationTaskDecorator(Task task) {
        super(task);
    }

    @Override
    public void setTitle(String title) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title cannot be empty");
        if (title.length() > 100) throw new IllegalArgumentException("Title too long");
        wrapped.setTitle(title);
    }

    @Override
    public void setDescription(String description) {
        if (description != null && description.length() > 500) throw new IllegalArgumentException("Description too long");
        wrapped.setDescription(description);
    }
}
