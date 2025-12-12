package com.taskmanagement.service;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.TaskStatus;
import com.taskmanagement.patterns.observer.TaskObserver;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Singleton pattern: TaskManager manages all tasks in the application.
 * There should only be one instance of TaskManager throughout the application
 * lifecycle.
 */
public class TaskManager {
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
    public void addTask(Task task) {
        tasks.add(task);
        notificationSystem.notifyTaskCreated(task);
        notifyTaskAdded(task);
    }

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

    public void deleteTask(Task task) {
        if (tasks.remove(task)) {
            notificationSystem.notifyTaskDeleted(task.getTitle());
            notifyTaskDeleted(task);
        }
    }

    public void deleteTaskById(String id) {
        findTaskById(id).ifPresent(this::deleteTask);
    }

    public Optional<Task> findTaskById(String id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst();
    }

    public List<Task> getAllTasks() {
        return Collections.unmodifiableList(tasks);
    }

    public List<Task> getTasksByStatus(TaskStatus status) {
        return tasks.stream()
                .filter(task -> task.getStatus() == status)
                .toList();
    }

    public void clearAllTasks() {
        tasks.clear();
        notifyTasksCleared();
    }

    public int getTaskCount() {
        return tasks.size();
    }
}
