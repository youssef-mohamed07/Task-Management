package com.taskmanagement.service;

import com.taskmanagement.model.Task;
import com.taskmanagement.view.NotificationToast;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Singleton pattern: NotificationSystem ensures consistent notification
 * delivery
 * across all tasks through a single point.
 * Thread-safe implementation for managing notifications in the application.
 */
public class NotificationSystem {
    private static NotificationSystem instance;
    private final List<String> notificationLog;
    private final DateTimeFormatter formatter;
    private boolean enabled;

    // Private constructor prevents instantiation from other classes
    private NotificationSystem() {
        this.notificationLog = new ArrayList<>();
        this.formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.enabled = true;
    }

    /**
     * Returns the singleton instance of NotificationSystem.
     * Thread-safe implementation using double-checked locking.
     */
    public static NotificationSystem getInstance() {
        if (instance == null) {
            synchronized (NotificationSystem.class) {
                if (instance == null) {
                    instance = new NotificationSystem();
                }
            }
        }
        return instance;
    }

    /**
     * Sends a notification for a task event.
     */
    public void notify(String message) {
        if (!enabled) {
            return;
        }
        String timestamp = LocalDateTime.now().format(formatter);
        String notification = String.format("[%s] %s", timestamp, message);
        notificationLog.add(notification);
        System.out.println("📢 NOTIFICATION: " + message);

        // Show GUI toast notification with default theme
        NotificationToast.showInfo(message);
    }

    /**
     * Sends a notification when a task is created.
     */
    public void notifyTaskCreated(Task task) {
        String message = String.format("Task created: '%s' (Priority: %s)",
                task.getTitle(), task.getPriority());

        String timestamp = LocalDateTime.now().format(formatter);
        String notification = String.format("[%s] %s", timestamp, message);
        notificationLog.add(notification);
        System.out.println("📢 NOTIFICATION: " + message);

        NotificationToast.showSuccess(message);
    }

    /**
     * Sends a notification when a task is updated.
     */
    public void notifyTaskUpdated(Task task) {
        String message = String.format("Task updated: '%s' (Status: %s)",
                task.getTitle(), task.getStatus());

        String timestamp = LocalDateTime.now().format(formatter);
        String notification = String.format("[%s] %s", timestamp, message);
        notificationLog.add(notification);
        System.out.println("📢 NOTIFICATION: " + message);

        NotificationToast.showInfo(message);
    }

    /**
     * Sends a notification when a task is deleted.
     */
    public void notifyTaskDeleted(String taskTitle) {
        String message = String.format("Task deleted: '%s'", taskTitle);

        String timestamp = LocalDateTime.now().format(formatter);
        String notification = String.format("[%s] %s", timestamp, message);
        notificationLog.add(notification);
        System.out.println("📢 NOTIFICATION: " + message);

        NotificationToast.showWarning(message);
    }

    /**
     * Sends a notification when a task is due soon.
     */
    public void notifyTaskDueSoon(Task task) {
        notify(String.format("⏰ Task due soon: '%s' (Due: %s)",
                task.getTitle(), task.getDueDate().format(formatter)));
    }

    /**
     * Sends a notification when a task is overdue.
     */
    public void notifyTaskOverdue(Task task) {
        notify(String.format("⚠️ Task OVERDUE: '%s' (Was due: %s)",
                task.getTitle(), task.getDueDate().format(formatter)));
    }

    /**
     * Returns all notifications logged since the application started.
     */
    public List<String> getNotificationLog() {
        return new ArrayList<>(notificationLog);
    }

    /**
     * Clears the notification log.
     */
    public void clearLog() {
        notificationLog.clear();
    }

    /**
     * Enables notification delivery.
     */
    public void enable() {
        this.enabled = true;
        System.out.println("✅ Notifications enabled");
    }

    /**
     * Disables notification delivery.
     */
    public void disable() {
        this.enabled = false;
        System.out.println("❌ Notifications disabled");
    }

    /**
     * Returns whether notifications are currently enabled.
     */
    public boolean isEnabled() {
        return enabled;
    }
}
