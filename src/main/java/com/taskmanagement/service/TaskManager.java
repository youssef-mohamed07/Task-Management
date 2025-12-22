package com.taskmanagement.service;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.TaskStatus;
import com.taskmanagement.patterns.observer.TaskObserver;
import com.taskmanagement.patterns.proxy.TaskOperations;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Singleton pattern: TaskManager manages all tasks in the application.
 * There should only be one instance of TaskManager throughout the application
 * lifecycle.
 * 
 * Implements TaskOperations interface for Proxy pattern compatibility.
 * Supports dependency injection for testing via setInstance().
 */
public class TaskManager implements TaskOperations {
    private static TaskManager instance;
    private final List<Task> tasks;
    private final List<TaskObserver> observers;
    private final NotificationSystem notificationSystem;

    // Private constructor prevents instantiation from other classes
    private TaskManager() {
        this.tasks = new ArrayList<>();
        this.observers = new ArrayList<>();
        this.notificationSystem = NotificationSystem.getInstance();
    }

    // Protected constructor for testing
    protected TaskManager(NotificationSystem notificationSystem) {
        this.tasks = new ArrayList<>();
        this.observers = new ArrayList<>();
        this.notificationSystem = notificationSystem;
    }

    /**
     * Returns the singleton instance of TaskManager.
     * Thread-safe implementation using synchronized method.
     */
    public static synchronized TaskManager getInstance() {
        if (instance == null) {
            instance = new TaskManager();
        }
        return instance;
    }

    /**
     * For testing purposes - allows injecting a mock instance.
     */
    public static synchronized void setInstance(TaskManager manager) {
        instance = manager;
    }

    /**
     * For testing purposes - resets the singleton instance.
     */
    public static synchronized void resetInstance() {
        instance = null;
    }

    // Observer pattern methods
    public void addObserver(TaskObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(TaskObserver observer) {
        observers.remove(observer);
    }

    private void notifyTaskAdded(Task task) {
        for (TaskObserver observer : observers) {
            observer.onTaskAdded(task);
        }
    }

    private void notifyTaskUpdated(Task task) {
        for (TaskObserver observer : observers) {
            observer.onTaskUpdated(task);
        }
    }

    private void notifyTaskDeleted(Task task) {
        for (TaskObserver observer : observers) {
            observer.onTaskDeleted(task);
        }
    }

    private void notifyTasksCleared() {
        for (TaskObserver observer : observers) {
            observer.onTasksCleared();
        }
    }

    // CRUD operations
    @Override
    public void addTask(Task task) {
        tasks.add(task);
        notificationSystem.notifyTaskCreated(task);
        notifyTaskAdded(task);
    }

    @Override
    public void updateTask(Task updatedTask) {
        Optional<Task> existingTask = findTaskById(updatedTask.getId());
        if (existingTask.isPresent()) {
            Task task = existingTask.get();
            task.setTitle(updatedTask.getTitle());
            task.setDescription(updatedTask.getDescription());
            task.setPriority(updatedTask.getPriority());
            task.setStatus(updatedTask.getStatus());
            task.setDueDate(updatedTask.getDueDate());
            task.setType(updatedTask.getType());
            notificationSystem.notifyTaskUpdated(task);
            notifyTaskUpdated(task);
        }
    }

    @Override
    public void deleteTask(Task task) {
        if (tasks.remove(task)) {
            notificationSystem.notifyTaskDeleted(task.getTitle());
            notifyTaskDeleted(task);
        }
    }

    @Override
    public void deleteTaskById(String id) {
        findTaskById(id).ifPresent(this::deleteTask);
    }

    @Override
    public Optional<Task> findTaskById(String id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<Task> getAllTasks() {
        return Collections.unmodifiableList(tasks);
    }

    @Override
    public List<Task> getTasksByStatus(TaskStatus status) {
        return tasks.stream()
                .filter(task -> task.getStatus() == status)
                .toList();
    }

    @Override
    public void clearAllTasks() {
        tasks.clear();
        notifyTasksCleared();
    }

    @Override
    public int getTaskCount() {
        return tasks.size();
    }
}
