package com.taskmanagement.patterns.decorator;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.TaskStatus;

/**
 * Decorator implementation: Adds logging behavior to tasks.
 */
public class LoggingTaskDecorator extends TaskDecorator {

    public LoggingTaskDecorator(Task task) {
        super(task);
    }

    @Override
    public void setStatus(TaskStatus status) {
        TaskStatus oldStatus = decoratedTask.getStatus();
        decoratedTask.setStatus(status);
        logStatusChange(oldStatus, status);
    }

    @Override
    public void setTitle(String title) {
        String oldTitle = decoratedTask.getTitle();
        decoratedTask.setTitle(title);
        logTitleChange(oldTitle, title);
    }

    private void logStatusChange(TaskStatus oldStatus, TaskStatus newStatus) {
        System.out.println(String.format("[LOG] Task '%s' status changed from %s to %s",
                decoratedTask.getTitle(), oldStatus, newStatus));
    }

    private void logTitleChange(String oldTitle, String newTitle) {
        System.out.println(String.format("[LOG] Task title changed from '%s' to '%s'",
                oldTitle, newTitle));
    }

    @Override
    public String getDescription() {
        return decoratedTask.getDescription() + " [Logged]";
    }
}
