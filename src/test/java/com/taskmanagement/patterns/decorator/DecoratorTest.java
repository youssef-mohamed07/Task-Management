package com.taskmanagement.patterns.decorator;

import com.taskmanagement.factory.TaskFactory;
import com.taskmanagement.model.Task;
import com.taskmanagement.model.TaskPriority;
import com.taskmanagement.model.TaskStatus;
import org.junit.jupiter.api.*;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Decorator pattern implementation.
 */
class DecoratorTest {

    private Task baseTask;

    @BeforeEach
    void setUp() {
        baseTask = TaskFactory.createNormal("Test Task", "Description",
            TaskPriority.MEDIUM, LocalDateTime.now().plusDays(1));
    }

    @Test
    @DisplayName("LoggingDecorator logs status changes")
    void testLoggingDecorator() {
        LoggingTaskDecorator logged = new LoggingTaskDecorator(baseTask);
        
        logged.setStatus(TaskStatus.IN_PROGRESS);
        
        assertEquals(TaskStatus.IN_PROGRESS, logged.getStatus());
        assertFalse(logged.getAuditLog().isEmpty());
    }

    @Test
    @DisplayName("ValidationDecorator rejects empty title")
    void testValidationDecoratorEmptyTitle() {
        ValidationTaskDecorator validated = new ValidationTaskDecorator(baseTask);
        
        assertThrows(IllegalArgumentException.class, () -> {
            validated.setTitle("");
        });
    }

    @Test
    @DisplayName("ValidationDecorator rejects long title")
    void testValidationDecoratorLongTitle() {
        ValidationTaskDecorator validated = new ValidationTaskDecorator(baseTask);
        String longTitle = "x".repeat(101);
        
        assertThrows(IllegalArgumentException.class, () -> {
            validated.setTitle(longTitle);
        });
    }

    @Test
    @DisplayName("ValidationDecorator accepts valid title")
    void testValidationDecoratorValidTitle() {
        ValidationTaskDecorator validated = new ValidationTaskDecorator(baseTask);
        
        validated.setTitle("Valid Title");
        
        assertEquals("Valid Title", validated.getTitle());
    }

    @Test
    @DisplayName("Decorators can be chained")
    void testDecoratorChaining() {
        Task decorated = new LoggingTaskDecorator(
            new ValidationTaskDecorator(baseTask)
        );
        
        decorated.setTitle("New Title");
        decorated.setStatus(TaskStatus.COMPLETED);
        
        assertEquals("New Title", decorated.getTitle());
        assertEquals(TaskStatus.COMPLETED, decorated.getStatus());
    }

    @Test
    @DisplayName("NotificationDecorator adds overdue warning")
    void testNotificationDecoratorOverdue() {
        Task overdueTask = TaskFactory.createNormal("Overdue", "Desc",
            TaskPriority.HIGH, LocalDateTime.now().minusDays(5));
        
        NotificationTaskDecorator notified = new NotificationTaskDecorator(overdueTask);
        
        assertTrue(notified.getDescription().contains("OVERDUE"));
    }

    @Test
    @DisplayName("getWrappedTask returns original task")
    void testGetWrappedTask() {
        LoggingTaskDecorator logged = new LoggingTaskDecorator(
            new ValidationTaskDecorator(baseTask)
        );
        
        Task original = logged.getWrappedTask();
        
        assertSame(baseTask, original);
    }
}
