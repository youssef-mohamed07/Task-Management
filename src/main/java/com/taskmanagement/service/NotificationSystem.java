package com.taskmanagement.service;

import com.taskmanagement.model.Task;
import com.taskmanagement.view.NotificationToast;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class NotificationSystem {
    private static NotificationSystem instance;
    private final List<String> log = new ArrayList<>();
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private boolean enabled = true;

    private NotificationSystem() {}

    public static synchronized NotificationSystem getInstance() {
        if (instance == null) instance = new NotificationSystem();
        return instance;
    }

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

    public void notifyTaskCreated(Task task) {
        log("Task created: '" + task.getTitle() + "'", NotificationToast.NotificationType.SUCCESS);
    }

    public void notifyTaskUpdated(Task task) {
        log("Task updated: '" + task.getTitle() + "'", NotificationToast.NotificationType.INFO);
    }

    public void notifyTaskDeleted(String title) {
        log("Task deleted: '" + title + "'", NotificationToast.NotificationType.WARNING);
    }

    public List<String> getNotificationLog() { return new ArrayList<>(log); }
    public void clearLog() { log.clear(); }
    public void enable() { enabled = true; }
    public void disable() { enabled = false; }
    public boolean isEnabled() { return enabled; }
}
