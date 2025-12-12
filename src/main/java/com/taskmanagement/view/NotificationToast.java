package com.taskmanagement.view;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
 * Ultra-Modern Toast Notification with gradient backgrounds, smooth animations,
 * icons, and multiple notification types.
 */
public class NotificationToast extends JWindow {

    private static final int WIDTH = 400;
    private static final int HEIGHT = 100;
    private static final int MARGIN = 20;

    private float opacity = 0f;
    private int yOffset = 50; // For slide-up animation

    // Notification Types
    public enum NotificationType {
        SUCCESS, INFO, WARNING, ERROR, DEFAULT
    }

    private NotificationType type;
    private Color color1;
    private Color color2;
    private String icon;

    public NotificationToast(String message, NotificationType type) {
        this.type = type;
        setThemeColors();

        setSize(WIDTH, HEIGHT);
        setAlwaysOnTop(true);
        setBackground(new Color(0, 0, 0, 0));

        // Modern gradient panel with glass effect
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

                int arc = 20;
                int width = getWidth() - 12;
                int height = getHeight() - 12;

                // Outer glow shadow
                for (int i = 8; i > 0; i--) {
                    g2.setColor(new Color(0, 0, 0, 15 - i));
                    g2.fillRoundRect(6 - i, 6 - i, width + i * 2, height + i * 2, arc + i, arc + i);
                }

                // Gradient background
                GradientPaint gradient = new GradientPaint(
                        0, 0, color1,
                        width, height, color2);
                g2.setPaint(gradient);
                g2.fillRoundRect(6, 6, width, height, arc, arc);

                // Glass overlay effect
                g2.setColor(new Color(255, 255, 255, 30));
                g2.fillRoundRect(6, 6, width, height / 2, arc, arc);

                // Subtle border
                g2.setColor(new Color(255, 255, 255, 100));
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(6, 6, width, height, arc, arc);

                g2.dispose();
            }
        };
        panel.setLayout(new BorderLayout(15, 0));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 15));

        // Icon panel
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        iconLabel.setForeground(Color.WHITE);

        // Message label with modern styling
        JLabel label = new JLabel("<html><div style='line-height:1.4;'>" + message + "</div></html>");
        label.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        label.setForeground(Color.WHITE);

        // Modern close button
        JButton closeBtn = new JButton("×") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (getModel().isPressed()) {
                    g2.setColor(new Color(255, 255, 255, 50));
                } else if (getModel().isRollover()) {
                    g2.setColor(new Color(255, 255, 255, 30));
                } else {
                    g2.setColor(new Color(255, 255, 255, 0));
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);

                super.paintComponent(g);
                g2.dispose();
            }
        };
        closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 24));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFocusPainted(false);
        closeBtn.setBorderPainted(false);
        closeBtn.setContentAreaFilled(false);
        closeBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        closeBtn.setPreferredSize(new Dimension(32, 32));
        closeBtn.addActionListener(e -> fadeOutAndSlide());

        panel.add(iconLabel, BorderLayout.WEST);
        panel.add(label, BorderLayout.CENTER);
        panel.add(closeBtn, BorderLayout.EAST);

        setContentPane(panel);

        positionToast();
        slideInAndFade();
        autoClose();
    }

    // Set theme colors based on notification type
    private void setThemeColors() {
        switch (type) {
            case SUCCESS:
                color1 = new Color(52, 211, 153); // Emerald
                color2 = new Color(16, 185, 129);
                icon = "✓";
                break;
            case INFO:
                color1 = new Color(96, 165, 250); // Blue
                color2 = new Color(59, 130, 246);
                icon = "ℹ";
                break;
            case WARNING:
                color1 = new Color(251, 191, 36); // Amber
                color2 = new Color(245, 158, 11);
                icon = "⚠";
                break;
            case ERROR:
                color1 = new Color(248, 113, 113); // Red
                color2 = new Color(239, 68, 68);
                icon = "✕";
                break;
            default:
                color1 = new Color(139, 92, 246); // Purple
                color2 = new Color(124, 58, 237);
                icon = "●";
        }
    }

    // Position bottom-right with offset for slide animation
    private void positionToast() {
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int x = screen.width - WIDTH - MARGIN;
        int y = screen.height - HEIGHT - MARGIN - 60 + yOffset;
        setLocation(x, y);
    }

    // Slide-in from bottom with fade-in animation
    private void slideInAndFade() {
        Timer timer = new Timer(15, null);
        timer.addActionListener(e -> {
            opacity += 0.06f;
            yOffset -= 3;

            if (opacity >= 1f)
                opacity = 1f;
            if (yOffset <= 0)
                yOffset = 0;

            if (opacity >= 1f && yOffset <= 0) {
                timer.stop();
            }

            setOpacity(Math.min(opacity, 0.98f));
            positionToast();
            setVisible(true);
        });
        timer.start();
    }

    // Slide-out to bottom with fade-out animation
    private void fadeOutAndSlide() {
        Timer timer = new Timer(15, null);
        timer.addActionListener(e -> {
            opacity -= 0.08f;
            yOffset += 2;

            if (opacity <= 0f) {
                opacity = 0f;
                timer.stop();
                dispose();
            }

            setOpacity(opacity);
            positionToast();
        });
        timer.start();
    }

    // Auto-dismiss after time
    private void autoClose() {
        Timer timer = new Timer(4000, e -> fadeOutAndSlide());
        timer.setRepeats(false);
        timer.start();
    }

    // Static helper methods for different notification types
    public static void showSuccess(String message) {
        SwingUtilities.invokeLater(() -> new NotificationToast(message, NotificationType.SUCCESS));
    }

    public static void showInfo(String message) {
        SwingUtilities.invokeLater(() -> new NotificationToast(message, NotificationType.INFO));
    }

    public static void showWarning(String message) {
        SwingUtilities.invokeLater(() -> new NotificationToast(message, NotificationType.WARNING));
    }

    public static void showError(String message) {
        SwingUtilities.invokeLater(() -> new NotificationToast(message, NotificationType.ERROR));
    }

    // Original method for backward compatibility (uses default purple theme)
    public static void showNotification(String msg) {
        SwingUtilities.invokeLater(() -> new NotificationToast(msg, NotificationType.DEFAULT));
    }
}
