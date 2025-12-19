package com.taskmanagement.view;

import com.taskmanagement.model.TaskPriority;
import com.taskmanagement.model.TaskStatus;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;

/**
 * Modern dialog for adding or editing a task.
 */
public class TaskDialog extends JDialog {
    private JTextField titleField;
    private JTextArea descriptionArea;
    private JComboBox<TaskPriority> priorityCombo;
    private JComboBox<TaskStatus> statusCombo;
    private JComboBox<String> taskTypeCombo;
    private JSpinner dueDateSpinner;
    private boolean confirmed = false;

    public TaskDialog(Frame owner, String title) {
        super(owner, title, true);
        initializeComponents();
        layoutComponents();
        setSize(550, 580);
        setLocationRelativeTo(owner);
        setResizable(false);
    }

    private void initializeComponents() {
        titleField = new JTextField(30);
        titleField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        titleField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ColorScheme.BORDER, 1),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)));

        descriptionArea = new JTextArea(4, 30);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descriptionArea.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));

        priorityCombo = createStyledCombo(TaskPriority.values());
        statusCombo = createStyledCombo(TaskStatus.values());
        taskTypeCombo = createStyledCombo(new String[] {
                "Normal", "Urgent", "Recurring", "Bug", "Feature", "Improvement"
        });

        SpinnerDateModel dateModel = new SpinnerDateModel();
        dueDateSpinner = new JSpinner(dateModel);
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dueDateSpinner, "yyyy-MM-dd HH:mm");
        dueDateSpinner.setEditor(dateEditor);
        dueDateSpinner.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        dueDateSpinner.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ColorScheme.BORDER, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
    }

    @SuppressWarnings("unchecked")
    private <T> JComboBox<T> createStyledCombo(T[] items) {
        JComboBox<T> combo = new JComboBox<>(items);
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        combo.setBackground(Color.WHITE);
        combo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ColorScheme.BORDER, 1),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        combo.setPreferredSize(new Dimension(200, 44));
        return combo;
    }

    private void layoutComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));
        mainPanel.setBackground(ColorScheme.BACKGROUND);

        // Header with gradient
        JPanel headerPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gradient = new GradientPaint(
                    0, 0, ColorScheme.GRADIENT_START,
                    getWidth(), 0, ColorScheme.GRADIENT_END
                );
                g2.setPaint(gradient);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        headerPanel.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        JLabel headerLabel = new JLabel(getTitle());
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headerLabel.setForeground(Color.WHITE);

        headerPanel.add(headerLabel, BorderLayout.WEST);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(24, 28, 16, 28));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 0, 8, 0);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        formPanel.add(createLabel("Title *"), gbc);
        gbc.gridy = 1; gbc.weightx = 1.0;
        formPanel.add(titleField, gbc);

        gbc.gridy = 2; gbc.weightx = 0;
        formPanel.add(createLabel("Description"), gbc);
        gbc.gridy = 3; gbc.weightx = 1.0; gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        JScrollPane descScroll = new JScrollPane(descriptionArea);
        descScroll.setBorder(BorderFactory.createLineBorder(ColorScheme.BORDER, 1));
        formPanel.add(descScroll, gbc);

        gbc.gridy = 4; gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JPanel comboRow1 = new JPanel(new GridLayout(1, 2, 16, 0));
        comboRow1.setOpaque(false);
        comboRow1.add(createFieldGroup("Type", taskTypeCombo));
        comboRow1.add(createFieldGroup("Priority", priorityCombo));
        formPanel.add(comboRow1, gbc);

        gbc.gridy = 5;
        JPanel comboRow2 = new JPanel(new GridLayout(1, 2, 16, 0));
        comboRow2.setOpaque(false);
        comboRow2.add(createFieldGroup("Status", statusCombo));
        comboRow2.add(createFieldGroup("Due Date", dueDateSpinner));
        formPanel.add(comboRow2, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        buttonPanel.setBackground(ColorScheme.BACKGROUND);
        buttonPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, ColorScheme.BORDER_LIGHT),
            BorderFactory.createEmptyBorder(16, 20, 16, 20)
        ));

        ModernButton cancelButton = new ModernButton("Cancel", ColorScheme.PRIMARY_MEDIUM);
        ModernButton saveButton = new ModernButton("Save Task", ColorScheme.SUCCESS);

        cancelButton.addActionListener(e -> {
            confirmed = false;
            dispose();
        });

        saveButton.addActionListener(e -> {
            if (validateInput()) {
                confirmed = true;
                dispose();
            }
        });

        buttonPanel.add(cancelButton);
        buttonPanel.add(saveButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(ColorScheme.TEXT_SECONDARY);
        return label;
    }

    private JPanel createFieldGroup(String labelText, JComponent field) {
        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setOpaque(false);

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(ColorScheme.TEXT_SECONDARY);

        panel.add(label, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        return panel;
    }

    private boolean validateInput() {
        if (titleField.getText().trim().isEmpty()) {
            titleField.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(ColorScheme.DANGER, 2),
                    BorderFactory.createEmptyBorder(10, 12, 10, 12)));

            JOptionPane.showMessageDialog(this,
                    "Please enter a task title",
                    "Required Field",
                    JOptionPane.WARNING_MESSAGE);
            titleField.requestFocus();
            return false;
        }
        return true;
    }

    public String getTaskTitle() { return titleField.getText().trim(); }
    public String getTaskDescription() { return descriptionArea.getText().trim(); }
    public TaskPriority getTaskPriority() { return (TaskPriority) priorityCombo.getSelectedItem(); }
    public TaskStatus getTaskStatus() { return (TaskStatus) statusCombo.getSelectedItem(); }
    public String getTaskType() { return (String) taskTypeCombo.getSelectedItem(); }
    public boolean isConfirmed() { return confirmed; }

    public LocalDateTime getDueDate() {
        java.util.Date date = (java.util.Date) dueDateSpinner.getValue();
        return LocalDateTime.ofInstant(date.toInstant(), java.time.ZoneId.systemDefault());
    }

    public void setTaskTitle(String title) { titleField.setText(title); }
    public void setTaskDescription(String description) { descriptionArea.setText(description); }
    public void setTaskPriority(TaskPriority priority) { priorityCombo.setSelectedItem(priority); }
    public void setTaskStatus(TaskStatus status) { statusCombo.setSelectedItem(status); }
    public void setTaskType(String type) { taskTypeCombo.setSelectedItem(type); }

    public void setDueDate(LocalDateTime dateTime) {
        java.util.Date date = java.util.Date.from(dateTime.atZone(java.time.ZoneId.systemDefault()).toInstant());
        dueDateSpinner.setValue(date);
    }
}
