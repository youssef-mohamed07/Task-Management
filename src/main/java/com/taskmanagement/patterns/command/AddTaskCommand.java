package com.taskmanagement.patterns.command;

import com.taskmanagement.model.Task;
import com.taskmanagement.service.TaskManager;

/**
 * Command implementation: Add a new task.
 */
public class AddTaskCommand implements Command {
    private final TaskManager taskManager;
    private final Task task;

    public AddTaskCommand(TaskManager taskManager, Task task) {
        this.taskManager = taskManager;
        this.task = task;
    }

    @Override
    public void execute() {
        taskManager.addTask(task);
    }

    @Override
    public void undo() {
        taskManager.deleteTask(task);
    }

    @Override
    public String getDescription() {
        return "Add task: " + task.getTitle();
    }
}
