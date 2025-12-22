package com.taskmanagement.patterns.decorator;

import com.taskmanagement.model.*;
import java.time.LocalDateTime;

/**
 * Base Decorator class for adding behavior to Tasks.
 * Uses the Decorator pattern to wrap tasks with additional functionality.
 */
public abstract class TaskDecorator extends Task {
    protected final Task wrapped;

    public TaskDecorator(Task task) {
        super(task.getTitle(), task.getDescription(), task.getPriority(), task.getDueDate());
        this.wrapped = task;
    }

    /**
     * Gets the original unwrapped task.
     */
    public Task getWrappedTask() {
        if (wrapped instanceof TaskDecorator) {
            return ((TaskDecorator) wrapped).getWrappedTask();
        }
        return wrapped;
    }

    @Override public String getId() { return wrapped.getId(); }
    @Override public String getTitle() { return wrapped.getTitle(); }
    @Override public String getDescription() { return wrapped.getDescription(); }
    @Override public TaskStatus getStatus() { return wrapped.getStatus(); }
    @Override public TaskPriority getPriority() { return wrapped.getPriority(); }
    @Override public LocalDateTime getDueDate() { return wrapped.getDueDate(); }
    @Override public String getType() { return wrapped.getType(); }
    @Override public User getAssignedUser() { return wrapped.getAssignedUser(); }
    @Override public void setAssignedUser(User user) { wrapped.setAssignedUser(user); }
}
