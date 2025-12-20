package com.taskmanagement.view;

import javax.swing.*;
import java.awt.*;

/**
 * Base dialog with common styling and layout patterns.
 */
public abstract class BaseDialog extends JDialog {

    protected JPanel mainPanel;
    protected JPanel headerPanel;
    protected JPanel contentPanel;
    protected JPanel buttonPanel;
    protected JLabel headerLabel;
    protected JLabel countLabel;

    public BaseDialog(Frame owner, String title, int width, int height) {
        super(owner, title, true);
        setSize(width, height);
        setLocationRelativeTo(owner);
        setResizable(false);
        initializeBase();
    }

    private void initializeBase() {
        mainPanel = new JPanel(new BorderLayout(0, 0));
        mainPanel.setBackground(ColorScheme.BACKGROUND);

        headerPanel = createGradientHeader();
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        buttonPanel = createButtonPanel();

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private JPanel createGradientHeader() {
        JPanel panel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                GradientPaint gradient = new GradientPaint(
                    0, 0, ColorScheme.GRADIENT_START,
                    getWidth(), 0, ColorScheme.GRADIENT_END
                );
                g2.setPaint(gradient);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        panel.setBorder(UIConstants.createHeaderPadding());

        headerLabel = new JLabel(getTitle());
        headerLabel.setFont(UIConstants.FONT_TITLE);
        headerLabel.setForeground(Color.WHITE);

        countLabel = new JLabel();
        countLabel.setFont(UIConstants.FONT_BOLD_MEDIUM);
        countLabel.setForeground(new Color(200, 210, 220));

        panel.add(headerLabel, BorderLayout.WEST);
        panel.add(countLabel, BorderLayout.EAST);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panel.setBackground(ColorScheme.BACKGROUND);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, ColorScheme.BORDER_LIGHT),
            UIConstants.createPanelPadding()
        ));
        return panel;
    }

    protected void setCountText(String text) {
        countLabel.setText(text);
    }

    protected void addButton(ModernButton button) {
        buttonPanel.add(button);
    }

    protected void addButtonSpacer() {
        buttonPanel.add(Box.createHorizontalStrut(20));
    }

    protected ModernButton createCloseButton() {
        ModernButton btn = new ModernButton("Close", ColorScheme.PRIMARY_MEDIUM);
        btn.addActionListener(e -> dispose());
        return btn;
    }

    protected JScrollPane createStyledScrollPane(JTable table) {
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);
        return scrollPane;
    }

    protected void styleTextField(JTextField field) {
        field.setFont(UIConstants.FONT_PLAIN_MEDIUM);
        field.setBorder(UIConstants.createFieldBorder());
    }

    protected JLabel createFormLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(UIConstants.FONT_BOLD);
        label.setForeground(ColorScheme.TEXT_SECONDARY);
        return label;
    }
}
