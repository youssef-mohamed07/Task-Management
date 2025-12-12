package com.taskmanagement.patterns.observer;

import com.taskmanagement.model.Task;

/**
 * Observer interface for the Observer pattern.
 * Classes implementing this interface will be notified of task changes.
 */
public interface TaskObserver {
    void onTaskAdded(Task task);

    void onTaskUpdated(Task task);

    void onTaskDeleted(Task task);

    void onTasksCleared();
}
