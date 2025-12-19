package com.taskmanagement.view;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
 * Modern Toast Notification with smooth animations.
 */
public class NotificationToast extends JWindow {

    private static final int WIDTH = 350;
    private static final int HEIGHT = 70;
    private static final int MARGIN = 24;

    private float opacity = 0f;
    private int yOffset = 30;

    public enum NotificationType {
        SUCCESS, INFO, WARNING, ERROR
    }

    private Color primaryColor;
    private Color secondaryColor;

    public NotificationToast(String message, NotificationType type) {
        setThemeColors(type);

        setSize(WIDTH, HEIGHT);
        setAlwaysOnTop(true);
        setBackground(new Color(0, 0, 0, 0));

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

                int arc = 12;
                int w = getWidth() - 8;
                int h = getHeight() - 8;

                // Shadow
                for (int i = 5; i > 0; i--) {
                    g2.setColor(new Color(0, 0, 0, 10 - i * 2));
                    g2.fill(new RoundRectangle2D.Float(4 - i/2, 4 + i/2, w + i, h + i/2, arc + i, arc + i));
                }

                // Background gradient
                GradientPaint gradient = new GradientPaint(
                    0, 0, primaryColor,
                    w, h, secondaryColor
                );
                g2.setPaint(gradient);
                g2.fill(new RoundRectangle2D.Float(4, 4, w, h, arc, arc));

                g2.dispose();
            }
        };
        panel.setLayout(new BorderLayout(12, 0));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 14));

        // Message
        JLabel label = new JLabel("<html><div style='width:260px;'>" + message + "</div></html>");
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setForeground(Color.WHITE);

        // Close button
        JButton closeBtn = new JButton("x") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (getModel().isRollover()) {
                    g2.setColor(new Color(255, 255, 255, 30));
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
                }

                g2.setColor(Color.WHITE);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth("x")) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString("x", x, y);

                g2.dispose();
            }
        };
        closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFocusPainted(false);
        closeBtn.setBorderPainted(false);
        closeBtn.setContentAreaFilled(false);
        closeBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        closeBtn.setPreferredSize(new Dimension(24, 24));
        closeBtn.addActionListener(e -> fadeOut());

        panel.add(label, BorderLayout.CENTER);
        panel.add(closeBtn, BorderLayout.EAST);

        setContentPane(panel);

        positionToast();
        fadeIn();
        autoClose();
    }

    private void setThemeColors(NotificationType type) {
        switch (type) {
            case SUCCESS:
                primaryColor = ColorScheme.SUCCESS;
                secondaryColor = new Color(36, 105, 85);
                break;
            case INFO:
                primaryColor = ColorScheme.PRIMARY_LIGHT;
                secondaryColor = ColorScheme.PRIMARY;
                break;
            case WARNING:
                primaryColor = ColorScheme.WARNING;
                secondaryColor = new Color(170, 125, 40);
                break;
            case ERROR:
                primaryColor = ColorScheme.DANGER;
                secondaryColor = new Color(150, 55, 55);
                break;
        }
    }

    private void positionToast() {
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int x = screen.width - WIDTH - MARGIN;
        int y = screen.height - HEIGHT - MARGIN - 50 + yOffset;
        setLocation(x, y);
    }

    private void fadeIn() {
        Timer timer = new Timer(12, null);
        timer.addActionListener(e -> {
            opacity += 0.08f;
            yOffset -= 2;

            if (opacity >= 1f) opacity = 1f;
            if (yOffset <= 0) yOffset = 0;

            if (opacity >= 1f && yOffset <= 0) {
                timer.stop();
            }

            setOpacity(Math.min(opacity, 0.97f));
            positionToast();
            setVisible(true);
        });
        timer.start();
    }

    private void fadeOut() {
        Timer timer = new Timer(12, null);
        timer.addActionListener(e -> {
            opacity -= 0.1f;
            yOffset += 2;

            if (opacity <= 0f) {
                opacity = 0f;
                timer.stop();
                dispose();
            }

            setOpacity(Math.max(opacity, 0f));
            positionToast();
        });
        timer.start();
    }

    private void autoClose() {
        Timer timer = new Timer(3500, e -> fadeOut());
        timer.setRepeats(false);
        timer.start();
    }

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

    public static void showNotification(String msg) {
        showInfo(msg);
    }
}
