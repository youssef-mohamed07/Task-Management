package com.taskmanagement.patterns.decorator;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.TaskStatus;

public class LoggingTaskDecorator extends TaskDecorator {

    public LoggingTaskDecorator(Task task) {
        super(task);
    }

    @Override
    public void setStatus(TaskStatus status) {
        System.out.println("[LOG] " + wrapped.getTitle() + ": " + wrapped.getStatus() + " -> " + status);
        wrapped.setStatus(status);
    }

    @Override
    public void setTitle(String title) {
        System.out.println("[LOG] Title: " + wrapped.getTitle() + " -> " + title);
        wrapped.setTitle(title);
    }
}
