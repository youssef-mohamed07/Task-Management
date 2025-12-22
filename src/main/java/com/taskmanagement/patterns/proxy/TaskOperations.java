package com.taskmanagement.patterns.proxy;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.TaskStatus;
import com.taskmanagement.patterns.observer.TaskObserver;

import java.util.List;
import java.util.Optional;

/**
 * Interface for task operations - used by Proxy pattern.
 * Both TaskManager and TaskManagerProxy implement this.
 */
public interface TaskOperations {
    
    void addTask(Task task);
    
    void updateTask(Task task);
    
    void deleteTask(Task task);
    
    void deleteTaskById(String id);
    
    Optional<Task> findTaskById(String id);
    
    List<Task> getAllTasks();
    
    List<Task> getTasksByStatus(TaskStatus status);
    
    void clearAllTasks();
    
    int getTaskCount();
    
    void addObserver(TaskObserver observer);
    
    void removeObserver(TaskObserver observer);
}
