package com.taskmanagement.patterns.decorator;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.TaskStatus;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Decorator that adds logging functionality to task operations.
 * Logs all changes to the task for audit purposes.
 */
public class LoggingTaskDecorator extends TaskDecorator {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final List<String> auditLog = new ArrayList<>();

    public LoggingTaskDecorator(Task task) {
        super(task);
        log("Task wrapped with logging decorator");
    }

    private void log(String message) {
        String entry = "[" + LocalDateTime.now().format(formatter) + "] " + 
                       wrapped.getTitle() + ": " + message;
        auditLog.add(entry);
        System.out.println("[LOG] " + entry);
    }

    @Override
    public void setStatus(TaskStatus status) {
        log("Status changed: " + wrapped.getStatus() + " -> " + status);
        wrapped.setStatus(status);
    }

    @Override
    public void setTitle(String title) {
        log("Title changed: " + wrapped.getTitle() + " -> " + title);
        wrapped.setTitle(title);
    }

    @Override
    public void setDescription(String description) {
        log("Description updated");
        wrapped.setDescription(description);
    }

    @Override
    public void setPriority(com.taskmanagement.model.TaskPriority priority) {
        log("Priority changed: " + wrapped.getPriority() + " -> " + priority);
        wrapped.setPriority(priority);
    }

    /**
     * Gets the audit log for this task.
     */
    public List<String> getAuditLog() {
        return new ArrayList<>(auditLog);
    }

    /**
     * Clears the audit log.
     */
    public void clearAuditLog() {
        auditLog.clear();
    }
}
