package com.taskmanagement.patterns.command;

import com.taskmanagement.model.Task;
import com.taskmanagement.service.TaskManager;

/**
 * Command implementation: Delete a task.
 */
public class DeleteTaskCommand implements Command {
    private final TaskManager taskManager;
    private final Task task;

    public DeleteTaskCommand(TaskManager taskManager, Task task) {
        this.taskManager = taskManager;
        this.task = task;
    }

    @Override
    public void execute() {
        taskManager.deleteTask(task);
    }

    @Override
    public void undo() {
        taskManager.addTask(task);
    }

    @Override
    public String getDescription() {
        return "Delete task: " + task.getTitle();
    }
}
