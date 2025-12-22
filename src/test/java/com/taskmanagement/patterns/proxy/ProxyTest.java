package com.taskmanagement.patterns.proxy;

import com.taskmanagement.factory.TaskFactory;
import com.taskmanagement.model.Task;
import com.taskmanagement.model.TaskPriority;
import com.taskmanagement.service.AuthService;
import com.taskmanagement.service.TaskManager;
import org.junit.jupiter.api.*;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Proxy Pattern - Security Proxy.
 */
class ProxyTest {

    private TaskManagerProxy proxy;

    @BeforeEach
    void setUp() {
        TaskManager.resetInstance();
        AuthService.resetInstance();
        proxy = new TaskManagerProxy();
    }

    @AfterEach
    void tearDown() {
        AuthService.getInstance().logout();
        TaskManager.getInstance().clearAllTasks();
        TaskManager.resetInstance();
        AuthService.resetInstance();
    }

    @Test
    @DisplayName("Proxy blocks unauthenticated add")
    void testBlockUnauthenticatedAdd() {
        Task task = createTestTask();
        
        assertThrows(SecurityException.class, () -> {
            proxy.addTask(task);
        });
    }

    @Test
    @DisplayName("Proxy allows authenticated admin to add")
    void testAllowAdminAdd() {
        AuthService.getInstance().login("admin@taskify.com");
        Task task = createTestTask();
        
        assertDoesNotThrow(() -> proxy.addTask(task));
        assertEquals(1, proxy.getTaskCount());
    }

    @Test
    @DisplayName("Proxy blocks developer from deleting")
    void testBlockDeveloperDelete() {
        // Admin adds task
        AuthService.getInstance().login("admin@taskify.com");
        Task task = createTestTask();
        proxy.addTask(task);
        
        // Developer tries to delete
        AuthService.getInstance().logout();
        AuthService.getInstance().login("john@taskify.com");
        
        assertThrows(SecurityException.class, () -> {
            proxy.deleteTask(task);
        });
    }

    @Test
    @DisplayName("Proxy allows read operations without auth")
    void testAllowReadWithoutAuth() {
        // Admin adds task first
        AuthService.getInstance().login("admin@taskify.com");
        proxy.addTask(createTestTask());
        AuthService.getInstance().logout();
        
        // Anonymous can read
        assertDoesNotThrow(() -> {
            proxy.getAllTasks();
            proxy.getTaskCount();
            proxy.findTaskById("any-id");
        });
    }

    @Test
    @DisplayName("Proxy blocks clearAllTasks without permission")
    void testBlockClearAll() {
        AuthService.getInstance().login("john@taskify.com"); // Developer
        
        assertThrows(SecurityException.class, () -> {
            proxy.clearAllTasks();
        });
    }

    @Test
    @DisplayName("Admin can clear all tasks")
    void testAdminClearAll() {
        AuthService.getInstance().login("admin@taskify.com");
        proxy.addTask(createTestTask());
        
        assertDoesNotThrow(() -> proxy.clearAllTasks());
        assertEquals(0, proxy.getTaskCount());
    }

    private Task createTestTask() {
        return TaskFactory.createNormal(
            "Test Task", 
            "Description",
            TaskPriority.MEDIUM, 
            LocalDateTime.now().plusDays(1)
        );
    }
}
