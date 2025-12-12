package com.taskmanagement.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Base User class representing a user in the task management system.
 */
public abstract class User {
    private String userId;
    private String name;
    private String email;
    private List<Task> assignedTasks;
    private boolean isActive;

    public User(String userId, String name, String email) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.assignedTasks = new ArrayList<>();
        this.isActive = true;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Task> getAssignedTasks() {
        return new ArrayList<>(assignedTasks);
    }

    public void assignTask(Task task) {
        if (!assignedTasks.contains(task)) {
            assignedTasks.add(task);
        }
    }

    public void unassignTask(Task task) {
        assignedTasks.remove(task);
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    /**
     * Returns the role of the user.
     */
    public abstract String getRole();

    /**
     * Returns the permissions associated with this user role.
     */
    public abstract List<String> getPermissions();

    /**
     * Checks if the user has a specific permission.
     */
    public boolean hasPermission(String permission) {
        return getPermissions().contains(permission);
    }

    @Override
    public String toString() {
        return String.format("%s: %s (%s) - %s", getRole(), name, email, 
            isActive ? "Active" : "Inactive");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        User user = (User) obj;
        return userId.equals(user.userId);
    }

    @Override
    public int hashCode() {
        return userId.hashCode();
    }
}
