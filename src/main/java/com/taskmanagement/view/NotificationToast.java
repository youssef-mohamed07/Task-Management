package com.taskmanagement.view;

import javax.swing.*;
import java.awt.*;

/**
 * Modern Toast Notification with smooth fade-in, fade-out, and slide-up
 * animation.
 */
public class NotificationToast extends JWindow {

    private static final int WIDTH = 360;
    private static final int HEIGHT = 90;
    private static final int MARGIN = 25;

    private float opacity = 0f; // For fade animation

    public NotificationToast(String message) {
        setSize(WIDTH, HEIGHT);
        setAlwaysOnTop(true);
        setBackground(new Color(0, 0, 0, 0)); // Transparent background

        // --- Modern rounded panel ---
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Shadow
                g2.setColor(new Color(0, 0, 0, 50));
                g2.fillRoundRect(5, 5, getWidth() - 10, getHeight() - 10, 20, 20);

                // Background
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth() - 10, getHeight() - 10, 20, 20);
            }
        };
        panel.setLayout(new BorderLayout());
        panel.setOpaque(false);

        // Message label
        JLabel label = new JLabel("<html><div style='padding:8px; width:260px;'>" + message + "</div></html>");
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setForeground(Color.BLACK);

        // Close button
        JButton closeBtn = new JButton("✕");
        closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        closeBtn.setFocusPainted(false);
        closeBtn.setBorderPainted(false);
        closeBtn.setContentAreaFilled(false);
        closeBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        closeBtn.addActionListener(e -> fadeOut());

        panel.add(label, BorderLayout.CENTER);
        panel.add(closeBtn, BorderLayout.EAST);

        setContentPane(panel);

        positionToast();
        fadeIn();
        autoClose();
    }

    // Position bottom-right
    private void positionToast() {
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int x = screen.width - WIDTH - MARGIN;
        int y = screen.height - HEIGHT - MARGIN - 50; // Taskbar clearance
        setLocation(x, y);
    }

    // Fade-in animation
    private void fadeIn() {
        Timer timer = new Timer(20, e -> {
            opacity += 0.05f;
            if (opacity >= 1f) {
                opacity = 1f;
                ((Timer) e.getSource()).stop();
            }
            setOpacity(opacity);
            setVisible(true);
        });
        timer.start();
    }

    // Fade-out animation
    private void fadeOut() {
        Timer timer = new Timer(20, e -> {
            opacity -= 0.05f;
            if (opacity <= 0f) {
                opacity = 0f;
                ((Timer) e.getSource()).stop();
                dispose();
            }
            setOpacity(opacity);
        });
        timer.start();
    }

    // Auto-dismiss after time
    private void autoClose() {
        Timer timer = new Timer(3500, e -> fadeOut());
        timer.setRepeats(false);
        timer.start();
    }

    // Public call
    public static void showNotification(String msg) {
        SwingUtilities.invokeLater(() -> new NotificationToast(msg));
    }
}
