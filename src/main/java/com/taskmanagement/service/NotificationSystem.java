package com.taskmanagement.service;

import com.taskmanagement.model.Task;
import com.taskmanagement.view.NotificationToast;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Singleton service for managing and displaying notifications.
 * Logs all notifications and shows toast messages.
 */
public class NotificationSystem {
    private static NotificationSystem instance;
    private final List<String> log = new ArrayList<>();
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private boolean enabled = true;

    private NotificationSystem() {}

    /**
     * Gets the singleton instance.
     */
    public static synchronized NotificationSystem getInstance() {
        if (instance == null) instance = new NotificationSystem();
        return instance;
    }

    /**
     * Logs a message and shows a toast notification.
     */
    private void log(String message, NotificationToast.NotificationType type) {
        if (!enabled) return;
        log.add("[" + LocalDateTime.now().format(formatter) + "] " + message);
        switch (type) {
            case SUCCESS -> NotificationToast.showSuccess(message);
            case WARNING -> NotificationToast.showWarning(message);
            case ERROR -> NotificationToast.showError(message);
            default -> NotificationToast.showInfo(message);
        }
    }

    /**
     * Notifies that a task was created.
     */
    public void notifyTaskCreated(Task task) {
        log("Task created: '" + task.getTitle() + "'", NotificationToast.NotificationType.SUCCESS);
    }

    /**
     * Notifies that a task was updated.
     */
    public void notifyTaskUpdated(Task task) {
        log("Task updated: '" + task.getTitle() + "'", NotificationToast.NotificationType.INFO);
    }

    /**
     * Notifies that a task was deleted.
     */
    public void notifyTaskDeleted(String title) {
        log("Task deleted: '" + title + "'", NotificationToast.NotificationType.WARNING);
    }

    /** Gets the notification log. */
    public List<String> getNotificationLog() { return new ArrayList<>(log); }

    /** Clears the notification log. */
    public void clearLog() { log.clear(); }

    /** Enables notifications. */
    public void enable() { enabled = true; }

    /** Disables notifications. */
    public void disable() { enabled = false; }

    /** Checks if notifications are enabled. */
    public boolean isEnabled() { return enabled; }
}
