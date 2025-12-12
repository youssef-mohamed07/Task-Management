package com.taskmanagement.patterns.command;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.TaskPriority;
import com.taskmanagement.model.TaskStatus;
import com.taskmanagement.service.TaskManager;

import java.time.LocalDateTime;

/**
 * Command implementation: Update an existing task.
 */
public class UpdateTaskCommand implements Command {
    private final TaskManager taskManager;
    private final Task task;
    private final String oldTitle;
    private final String oldDescription;
    private final TaskStatus oldStatus;
    private final TaskPriority oldPriority;
    private final LocalDateTime oldDueDate;

    private final String newTitle;
    private final String newDescription;
    private final TaskStatus newStatus;
    private final TaskPriority newPriority;
    private final LocalDateTime newDueDate;

    public UpdateTaskCommand(TaskManager taskManager, Task task,
            String newTitle, String newDescription,
            TaskStatus newStatus, TaskPriority newPriority,
            LocalDateTime newDueDate) {
        this.taskManager = taskManager;
        this.task = task;

        // Store old values
        this.oldTitle = task.getTitle();
        this.oldDescription = task.getDescription();
        this.oldStatus = task.getStatus();
        this.oldPriority = task.getPriority();
        this.oldDueDate = task.getDueDate();

        // Store new values
        this.newTitle = newTitle;
        this.newDescription = newDescription;
        this.newStatus = newStatus;
        this.newPriority = newPriority;
        this.newDueDate = newDueDate;
    }

    @Override
    public void execute() {
        task.setTitle(newTitle);
        task.setDescription(newDescription);
        task.setStatus(newStatus);
        task.setPriority(newPriority);
        task.setDueDate(newDueDate);
        taskManager.updateTask(task);
    }

    @Override
    public void undo() {
        task.setTitle(oldTitle);
        task.setDescription(oldDescription);
        task.setStatus(oldStatus);
        task.setPriority(oldPriority);
        task.setDueDate(oldDueDate);
        taskManager.updateTask(task);
    }

    @Override
    public String getDescription() {
        return "Update task: " + task.getTitle();
    }
}
