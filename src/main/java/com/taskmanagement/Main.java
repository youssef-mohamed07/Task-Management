package com.taskmanagement;

import com.taskmanagement.controller.TaskController;
import com.taskmanagement.view.MainFrame;
import javax.swing.*;

/**
 * Main entry point for the Task Management application.
 * Initializes the UI and controller.
 */
public class Main {

    /**
     * Application entry point.
     */
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            TaskController controller = new TaskController(mainFrame);
            controller.addSampleData();
            mainFrame.setVisible(true);
        });
    }
}
