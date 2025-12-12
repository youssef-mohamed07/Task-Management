package com.taskmanagement;

import com.taskmanagement.factory.TaskFactory;
import com.taskmanagement.factory.UserRoleFactory;
import com.taskmanagement.model.*;
import com.taskmanagement.service.NotificationSystem;
import com.taskmanagement.service.TaskManager;

import java.time.LocalDateTime;

/**
 * Demo class showcasing the Singleton and Factory patterns implementation
 * in the Task Management System.
 */
public class PatternDemo {

    public static void main(String[] args) {
        System.out.println("=== TASK MANAGEMENT SYSTEM - DESIGN PATTERNS DEMO ===\n");

        // 1. SINGLETON PATTERN - Task Manager
        System.out.println("1. SINGLETON PATTERN - Task Manager");
        System.out.println("   Creating TaskManager instances...");
        TaskManager tm1 = TaskManager.getInstance();
        TaskManager tm2 = TaskManager.getInstance();
        System.out.println("   TaskManager instance 1: " + tm1);
        System.out.println("   TaskManager instance 2: " + tm2);
        System.out.println("   Same instance? " + (tm1 == tm2));
        System.out.println();

        // 2. SINGLETON PATTERN - Notification System
        System.out.println("2. SINGLETON PATTERN - Notification System");
        System.out.println("   Creating NotificationSystem instances...");
        NotificationSystem ns1 = NotificationSystem.getInstance();
        NotificationSystem ns2 = NotificationSystem.getInstance();
        System.out.println("   NotificationSystem instance 1: " + ns1);
        System.out.println("   NotificationSystem instance 2: " + ns2);
        System.out.println("   Same instance? " + (ns1 == ns2));
        System.out.println();

        // 3. FACTORY PATTERN - Task Types (Bug, Feature, Improvement)
        System.out.println("3. FACTORY PATTERN - Task Types");
        System.out.println("   Creating different task types using TaskFactory...\n");

        // Create Bug task
        Task bugTask = TaskFactory.createBugTask(
            "Fix login authentication",
            "Users cannot login with correct credentials",
            TaskPriority.HIGH,
            LocalDateTime.now().plusDays(2),
            "Critical",
            "Authentication Module"
        );
        System.out.println("   Created: " + bugTask);
        tm1.addTask(bugTask);

        // Create Feature task
        Task featureTask = TaskFactory.createFeatureTask(
            "Add dark mode",
            "Implement dark theme for better UX",
            TaskPriority.MEDIUM,
            LocalDateTime.now().plusDays(7),
            "UI/UX",
            5
        );
        System.out.println("   Created: " + featureTask);
        tm1.addTask(featureTask);

        // Create Improvement task
        Task improvementTask = TaskFactory.createImprovementTask(
            "Optimize database queries",
            "Reduce query execution time by 50%",
            TaskPriority.MEDIUM,
            LocalDateTime.now().plusDays(5),
            "Performance",
            "Database Layer"
        );
        System.out.println("   Created: " + improvementTask);
        tm1.addTask(improvementTask);

        System.out.println();

        // 4. FACTORY PATTERN - User Roles (Admin, Developer, Tester)
        System.out.println("4. FACTORY PATTERN - User Roles");
        System.out.println("   Creating role-specific users using UserRoleFactory...\n");

        // Create Admin user
        User admin = UserRoleFactory.createAdmin(
            "ADM001",
            "Alice Johnson",
            "alice.johnson@company.com"
        );
        System.out.println("   Created: " + admin);
        System.out.println("   Permissions: " + admin.getPermissions());
        System.out.println();

        // Create Developer user
        User developer = UserRoleFactory.createDeveloper(
            "DEV001",
            "Bob Smith",
            "bob.smith@company.com",
            "Java",
            "Backend"
        );
        System.out.println("   Created: " + developer);
        System.out.println("   Permissions: " + developer.getPermissions());
        System.out.println();

        // Create Tester user
        User tester = UserRoleFactory.createTester(
            "TST001",
            "Carol Martinez",
            "carol.martinez@company.com",
            "Automation"
        );
        System.out.println("   Created: " + tester);
        System.out.println("   Permissions: " + tester.getPermissions());
        System.out.println();

        // 5. Assign tasks to users
        System.out.println("5. TASK ASSIGNMENT");
        developer.assignTask(bugTask);
        developer.assignTask(featureTask);
        tester.assignTask(improvementTask);
        System.out.println("   " + developer.getName() + " assigned tasks: " + developer.getAssignedTasks().size());
        System.out.println("   " + tester.getName() + " assigned tasks: " + tester.getAssignedTasks().size());
        System.out.println();

        // 6. Demonstrate notification system integration
        System.out.println("6. NOTIFICATION SYSTEM (Integrated with TaskManager)");
        System.out.println("   All task operations automatically send notifications...\n");
        
        bugTask.setStatus(TaskStatus.IN_PROGRESS);
        tm1.updateTask(bugTask);
        
        System.out.println("\n   Total notifications sent: " + ns1.getNotificationLog().size());
        System.out.println();

        // 7. Using Factory with enum
        System.out.println("7. FACTORY PATTERN - Using Enums");
        Task normalTask = TaskFactory.createTask(
            TaskFactory.TaskType.NORMAL,
            "Regular task",
            "Standard work item",
            TaskPriority.LOW,
            LocalDateTime.now().plusDays(10)
        );
        System.out.println("   Created via enum: " + normalTask);

        User devFromEnum = UserRoleFactory.createUser(
            UserRoleFactory.UserRole.DEVELOPER,
            "DEV002",
            "David Lee",
            "david.lee@company.com"
        );
        System.out.println("   Created via enum: " + devFromEnum);
        System.out.println();

        // 8. Summary
        System.out.println("=== SUMMARY ===");
        System.out.println("Total tasks managed: " + tm1.getTaskCount());
        System.out.println("Notification system enabled: " + ns1.isEnabled());
        System.out.println("\nDesign Patterns Implemented:");
        System.out.println("✓ Singleton Pattern - TaskManager (single point for task data)");
        System.out.println("✓ Singleton Pattern - NotificationSystem (consistent notifications)");
        System.out.println("✓ Factory Pattern - TaskFactory (Bug, Feature, Improvement types)");
        System.out.println("✓ Factory Pattern - UserRoleFactory (Admin, Developer, Tester roles)");
        System.out.println("\n=== DEMO COMPLETE ===");
    }
}
