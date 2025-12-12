package com.taskmanagement;

import com.taskmanagement.controller.TaskController;
import com.taskmanagement.view.MainFrame;

import javax.swing.*;
import java.awt.*;

/**
 * Main application entry point.
 * Demonstrates 7 design patterns in a Task Management application:
 * 1. Singleton - TaskManager
 * 2. Factory - TaskFactory
 * 3. Observer - TaskObserver
 * 4. Strategy - Sort/Filter strategies
 * 5. Command - Undo/Redo functionality
 * 6. Decorator - Task decorators (Logging, Validation, Notification)
 * 7. MVC - Overall architecture
 */
public class Main {
    public static void main(String[] args) {
        // Set modern look and feel
        try {
            // Try FlatLaf or Nimbus for modern look, fallback to system
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

            // Custom UI tweaks for better appearance
            UIManager.put("Button.arc", 8);
            UIManager.put("Component.arc", 8);
            UIManager.put("TextComponent.arc", 8);
            UIManager.put("ScrollBar.thumbArc", 999);
            UIManager.put("ScrollBar.thumbInsets", new Insets(2, 2, 2, 2));

        } catch (Exception e) {
            System.err.println("Failed to set look and feel: " + e.getMessage());
        }

        // Create and show GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            TaskController controller = new TaskController(mainFrame);

            // Load sample data
            controller.addSampleData();

            // Show the main window
            mainFrame.setVisible(true);

            System.out.println("=".repeat(80));
            System.out.println("TASK MANAGEMENT PRO - Started Successfully!");
            System.out.println("=".repeat(80));
            System.out.println("Modern UI with Beautiful Design");
            System.out.println("Design Patterns Demonstrated:");
            System.out.println("   1. Singleton Pattern    - TaskManager (single instance)");
            System.out.println("   2. Factory Pattern      - TaskFactory (creates different task types)");
            System.out.println("   3. Observer Pattern     - TaskObserver (notifies views of changes)");
            System.out.println("   4. Strategy Pattern     - TaskSortStrategy (interchangeable algorithms)");
            System.out.println("   5. Command Pattern      - Command classes (undo/redo support)");
            System.out.println("   6. Decorator Pattern    - TaskDecorator (dynamic behaviors)");
            System.out.println("   7. MVC Pattern          - Model-View-Controller (separation of concerns)");
            System.out.println("=".repeat(80));
            System.out.println("Tip: Enjoy the beautiful, modern interface!");
            System.out.println("=".repeat(80));
        });
    }
}
