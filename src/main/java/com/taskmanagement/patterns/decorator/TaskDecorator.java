package com.taskmanagement.patterns.decorator;

import com.taskmanagement.model.*;
import java.time.LocalDateTime;

public abstract class TaskDecorator extends Task {
    protected final Task wrapped;

    public TaskDecorator(Task task) {
        super(task.getTitle(), task.getDescription(), task.getPriority(), task.getDueDate());
        this.wrapped = task;
    }

    @Override public String getId() { return wrapped.getId(); }
    @Override public String getTitle() { return wrapped.getTitle(); }
    @Override public String getDescription() { return wrapped.getDescription(); }
    @Override public TaskStatus getStatus() { return wrapped.getStatus(); }
    @Override public TaskPriority getPriority() { return wrapped.getPriority(); }
    @Override public LocalDateTime getDueDate() { return wrapped.getDueDate(); }
    @Override public String getType() { return wrapped.getType(); }
}
