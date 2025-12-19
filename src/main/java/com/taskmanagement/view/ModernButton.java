package com.taskmanagement.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

/**
 * Modern styled button with smooth hover effects and shadows.
 */
public class ModernButton extends JButton {
    private Color normalColor;
    private Color hoverColor;
    private Color pressedColor;
    private boolean isHovered = false;
    private boolean isPressed = false;
    private int shadowSize = 3;
    private int cornerRadius = 10;

    public ModernButton(String text, Color color) {
        super(text);
        this.normalColor = color;
        this.hoverColor = brighten(color, 0.15f);
        this.pressedColor = darken(color, 0.1f);

        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI", Font.BOLD, 13));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setBackground(normalColor);

        setBorder(BorderFactory.createEmptyBorder(10, 24, 10, 24));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (isEnabled()) {
                    isHovered = true;
                    repaint();
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                isPressed = false;
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                if (isEnabled()) {
                    isPressed = true;
                    repaint();
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                isPressed = false;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        int width = getWidth();
        int height = getHeight();

        // Draw shadow
        if (isEnabled() && !isPressed) {
            for (int i = shadowSize; i > 0; i--) {
                g2.setColor(new Color(0, 0, 0, 20 / i));
                g2.fill(new RoundRectangle2D.Float(i, i + 1, width - i * 2, height - i * 2, cornerRadius, cornerRadius));
            }
        }

        // Determine background color
        Color bgColor;
        if (!isEnabled()) {
            bgColor = new Color(180, 190, 200); // Light gray for disabled
        } else if (isPressed) {
            bgColor = pressedColor;
        } else if (isHovered) {
            bgColor = hoverColor;
        } else {
            bgColor = normalColor;
        }

        // Draw button background with gradient
        GradientPaint gradient = new GradientPaint(
            0, 0, brighten(bgColor, 0.05f),
            0, height, darken(bgColor, 0.05f)
        );
        g2.setPaint(gradient);
        g2.fill(new RoundRectangle2D.Float(0, 0, width - 1, height - 1, cornerRadius, cornerRadius));

        // Draw subtle top highlight
        g2.setColor(new Color(255, 255, 255, 40));
        g2.fill(new RoundRectangle2D.Float(1, 1, width - 3, height / 2 - 1, cornerRadius - 1, cornerRadius - 1));

        g2.dispose();
        super.paintComponent(g);
    }

    @Override
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        if (!enabled) {
            setForeground(new Color(130, 140, 150)); // Darker text for disabled
            setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
        } else {
            setForeground(Color.WHITE);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
        repaint();
    }

    private Color brighten(Color color, float fraction) {
        int r = Math.min(255, (int) (color.getRed() + 255 * fraction));
        int g = Math.min(255, (int) (color.getGreen() + 255 * fraction));
        int b = Math.min(255, (int) (color.getBlue() + 255 * fraction));
        return new Color(r, g, b);
    }

    private Color darken(Color color, float fraction) {
        int r = Math.max(0, (int) (color.getRed() * (1 - fraction)));
        int g = Math.max(0, (int) (color.getGreen() * (1 - fraction)));
        int b = Math.max(0, (int) (color.getBlue() * (1 - fraction)));
        return new Color(r, g, b);
    }
}
