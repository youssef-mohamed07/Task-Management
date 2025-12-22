package com.taskmanagement.service;

import com.taskmanagement.model.Task;
import com.taskmanagement.patterns.decorator.LoggingTaskDecorator;
import com.taskmanagement.patterns.decorator.ValidationTaskDecorator;

/**
 * Service layer that integrates Decorators with TaskManager.
 * This ensures decorators are actually used in the system.
 */
public class TaskService {
    private static TaskService instance;
    private final TaskManager taskManager;
    private boolean loggingEnabled = true;
    private boolean validationEnabled = true;

    private TaskService() {
        this.taskManager = TaskManager.getInstance();
    }

    public static synchronized TaskService getInstance() {
        if (instance == null) {
            instance = new TaskService();
        }
        return instance;
    }

    /**
     * Adds a task with decorators applied based on settings.
     */
    public void addTask(Task task) {
        Task decoratedTask = applyDecorators(task);
        taskManager.addTask(decoratedTask);
    }

    /**
     * Updates a task with validation.
     */
    public void updateTask(Task task, String newTitle, String newDescription) {
        if (validationEnabled) {
            Task validator = new ValidationTaskDecorator(task);
            validator.setTitle(newTitle);
            validator.setDescription(newDescription);
        } else {
            task.setTitle(newTitle);
            task.setDescription(newDescription);
        }
        taskManager.updateTask(task);
    }

    /**
     * Applies decorators to a task based on current settings.
     */
    private Task applyDecorators(Task task) {
        Task result = task;
        
        if (validationEnabled) {
            result = new ValidationTaskDecorator(result);
        }
        if (loggingEnabled) {
            result = new LoggingTaskDecorator(result);
        }
        
        return result;
    }

    public void setLoggingEnabled(boolean enabled) {
        this.loggingEnabled = enabled;
    }

    public void setValidationEnabled(boolean enabled) {
        this.validationEnabled = enabled;
    }

    public boolean isLoggingEnabled() {
        return loggingEnabled;
    }

    public boolean isValidationEnabled() {
        return validationEnabled;
    }

    public TaskManager getTaskManager() {
        return taskManager;
    }
}
