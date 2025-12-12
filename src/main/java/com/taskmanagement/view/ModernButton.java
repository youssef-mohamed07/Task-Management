package com.taskmanagement.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Modern styled button with hover effects.
 */
public class ModernButton extends JButton {
    private Color normalColor;
    private Color hoverColor;
    private Color pressedColor;
    private boolean isHovered = false;

    public ModernButton(String text, Color color) {
        super(text);
        this.normalColor = color;
        this.hoverColor = color.brighter();
        this.pressedColor = color.darker();

        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(true);
        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI", Font.BOLD, 12));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setBackground(normalColor);

        // Padding
        setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));

        // Mouse listeners for hover effect
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                isHovered = true;
                setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                setBackground(normalColor);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                setBackground(pressedColor);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                setBackground(isHovered ? hoverColor : normalColor);
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw rounded background
        if (isEnabled()) {
            g2.setColor(getBackground());
        } else {
            g2.setColor(new Color(150, 150, 150)); // Light gray for disabled state
        }
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);

        g2.dispose();
        super.paintComponent(g);
    }

    @Override
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        if (!enabled) {
            setForeground(new Color(200, 200, 200)); // Lighter text when disabled
            setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
        } else {
            setForeground(Color.WHITE);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
        repaint();
    }
}
