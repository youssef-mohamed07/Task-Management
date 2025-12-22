package com.taskmanagement.service;

import com.taskmanagement.factory.TaskFactory;
import com.taskmanagement.model.Task;
import com.taskmanagement.model.TaskPriority;
import com.taskmanagement.model.TaskStatus;
import org.junit.jupiter.api.*;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for TaskManager demonstrating testable Singleton.
 */
class TaskManagerTest {

    private TaskManager taskManager;

    @BeforeEach
    void setUp() {
        // Reset singleton before each test
        TaskManager.resetInstance();
        taskManager = TaskManager.getInstance();
    }

    @AfterEach
    void tearDown() {
        taskManager.clearAllTasks();
        TaskManager.resetInstance();
    }

    @Test
    @DisplayName("Singleton returns same instance")
    void testSingletonInstance() {
        TaskManager instance1 = TaskManager.getInstance();
        TaskManager instance2 = TaskManager.getInstance();
        assertSame(instance1, instance2);
    }

    @Test
    @DisplayName("Add task increases count")
    void testAddTask() {
        Task task = TaskFactory.createNormal("Test Task", "Description", 
            TaskPriority.MEDIUM, LocalDateTime.now().plusDays(1));
        
        taskManager.addTask(task);
        
        assertEquals(1, taskManager.getTaskCount());
    }

    @Test
    @DisplayName("Delete task decreases count")
    void testDeleteTask() {
        Task task = TaskFactory.createNormal("Test Task", "Description", 
            TaskPriority.MEDIUM, LocalDateTime.now().plusDays(1));
        
        taskManager.addTask(task);
        taskManager.deleteTask(task);
        
        assertEquals(0, taskManager.getTaskCount());
    }

    @Test
    @DisplayName("Find task by ID")
    void testFindTaskById() {
        Task task = TaskFactory.createNormal("Test Task", "Description", 
            TaskPriority.MEDIUM, LocalDateTime.now().plusDays(1));
        
        taskManager.addTask(task);
        
        assertTrue(taskManager.findTaskById(task.getId()).isPresent());
        assertEquals(task, taskManager.findTaskById(task.getId()).get());
    }

    @Test
    @DisplayName("Filter tasks by status")
    void testGetTasksByStatus() {
        Task todo = TaskFactory.createNormal("Todo", "Desc", TaskPriority.LOW, LocalDateTime.now());
        Task inProgress = TaskFactory.createNormal("In Progress", "Desc", TaskPriority.MEDIUM, LocalDateTime.now());
        inProgress.setStatus(TaskStatus.IN_PROGRESS);
        
        taskManager.addTask(todo);
        taskManager.addTask(inProgress);
        
        assertEquals(1, taskManager.getTasksByStatus(TaskStatus.TODO).size());
        assertEquals(1, taskManager.getTasksByStatus(TaskStatus.IN_PROGRESS).size());
    }

    @Test
    @DisplayName("Update task modifies values")
    void testUpdateTask() {
        Task task = TaskFactory.createNormal("Original", "Desc", 
            TaskPriority.LOW, LocalDateTime.now());
        taskManager.addTask(task);
        
        task.setTitle("Updated");
        task.setPriority(TaskPriority.HIGH);
        taskManager.updateTask(task);
        
        Task found = taskManager.findTaskById(task.getId()).orElseThrow();
        assertEquals("Updated", found.getTitle());
        assertEquals(TaskPriority.HIGH, found.getPriority());
    }
}
