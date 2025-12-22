package com.taskmanagement.patterns.proxy;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.TaskStatus;
import com.taskmanagement.patterns.observer.TaskObserver;
import com.taskmanagement.service.AuthService;
import com.taskmanagement.service.TaskManager;

import java.util.List;
import java.util.Optional;

/**
 * Proxy Pattern: Security Proxy for TaskManager.
 * Controls access to TaskManager based on user permissions.
 * 
 * This proxy intercepts all calls to TaskManager and checks
 * if the current user has the required permissions.
 */
public class TaskManagerProxy implements TaskOperations {
    
    private final TaskManager realTaskManager;
    private final AuthService authService;
    
    public TaskManagerProxy() {
        this.realTaskManager = TaskManager.getInstance();
        this.authService = AuthService.getInstance();
    }
    
    // For testing - allow injection
    public TaskManagerProxy(TaskManager taskManager, AuthService authService) {
        this.realTaskManager = taskManager;
        this.authService = authService;
    }
    
    @Override
    public void addTask(Task task) {
        checkPermission("CREATE_TASK", "create tasks");
        realTaskManager.addTask(task);
        logAction("Created task: " + task.getTitle());
    }
    
    @Override
    public void updateTask(Task task) {
        checkPermission("EDIT_TASK", "edit tasks");
        realTaskManager.updateTask(task);
        logAction("Updated task: " + task.getTitle());
    }
    
    @Override
    public void deleteTask(Task task) {
        checkPermission("DELETE_TASK", "delete tasks");
        realTaskManager.deleteTask(task);
        logAction("Deleted task: " + task.getTitle());
    }
    
    @Override
    public void deleteTaskById(String id) {
        checkPermission("DELETE_TASK", "delete tasks");
        realTaskManager.deleteTaskById(id);
        logAction("Deleted task with ID: " + id);
    }
    
    @Override
    public Optional<Task> findTaskById(String id) {
        // Read operations - no permission needed
        return realTaskManager.findTaskById(id);
    }
    
    @Override
    public List<Task> getAllTasks() {
        // Read operations - no permission needed
        return realTaskManager.getAllTasks();
    }
    
    @Override
    public List<Task> getTasksByStatus(TaskStatus status) {
        return realTaskManager.getTasksByStatus(status);
    }
    
    @Override
    public void clearAllTasks() {
        checkPermission("DELETE_TASK", "clear all tasks");
        realTaskManager.clearAllTasks();
        logAction("Cleared all tasks");
    }
    
    @Override
    public int getTaskCount() {
        return realTaskManager.getTaskCount();
    }
    
    @Override
    public void addObserver(TaskObserver observer) {
        realTaskManager.addObserver(observer);
    }
    
    @Override
    public void removeObserver(TaskObserver observer) {
        realTaskManager.removeObserver(observer);
    }
    
    /**
     * Checks if current user has the required permission.
     * Throws SecurityException if not authorized.
     */
    private void checkPermission(String permission, String action) {
        if (!authService.isLoggedIn()) {
            throw new SecurityException("You must be logged in to " + action);
        }
        if (!authService.hasPermission(permission)) {
            String user = authService.getCurrentUser().getName();
            throw new SecurityException(
                "User '" + user + "' does not have permission to " + action
            );
        }
    }
    
    /**
     * Logs the action for audit purposes.
     */
    private void logAction(String action) {
        String user = authService.isLoggedIn() 
            ? authService.getCurrentUser().getName() 
            : "Anonymous";
        System.out.println("[PROXY] " + user + " - " + action);
    }
    
    /**
     * Gets the real TaskManager (for cases where proxy needs to be bypassed).
     */
    public TaskManager getRealTaskManager() {
        return realTaskManager;
    }
}
