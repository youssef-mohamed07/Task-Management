package com.taskmanagement.model;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Base Task class representing a task in the management system.
 */
public class Task {
    private String id;
    private String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private LocalDateTime dueDate;
    private LocalDateTime createdDate;
    private TaskType taskType;
    private User assignedUser;

    public Task(String title, String description, TaskPriority priority, LocalDateTime dueDate) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.status = TaskStatus.TODO;
        this.createdDate = LocalDateTime.now();
        this.taskType = TaskType.NORMAL;
    }

    // Protected constructor for factory pattern
    protected Task(String title, String description, TaskPriority priority, LocalDateTime dueDate, TaskType taskType) {
        this(title, description, priority, dueDate);
        this.taskType = taskType;
    }

    // Legacy constructor for backward compatibility
    protected Task(String title, String description, TaskPriority priority, LocalDateTime dueDate, String type) {
        this(title, description, priority, dueDate);
        this.taskType = TaskType.fromString(type);
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public void setPriority(TaskPriority priority) {
        this.priority = priority;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public String getType() {
        return taskType.getDisplayName();
    }

    public void setType(String type) {
        this.taskType = TaskType.fromString(type);
    }

    public TaskType getTaskType() {
        return taskType;
    }

    public void setTaskType(TaskType taskType) {
        this.taskType = taskType;
    }

    public User getAssignedUser() {
        return assignedUser;
    }

    public void setAssignedUser(User user) {
        this.assignedUser = user;
    }

    public boolean isAssigned() {
        return assignedUser != null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Task task = (Task) o;
        return Objects.equals(id, task.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Task{id='%s', title='%s', status=%s, priority=%s, type='%s', assigned=%s}",
                id, title, status, priority, taskType.getDisplayName(), 
                assignedUser != null ? assignedUser.getName() : "Unassigned");
    }
}
