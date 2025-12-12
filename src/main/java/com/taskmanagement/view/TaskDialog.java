package com.taskmanagement.view;

import com.taskmanagement.model.TaskPriority;
import com.taskmanagement.model.TaskStatus;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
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
        setSize(600, 550);
        setLocationRelativeTo(owner);
        getContentPane().setBackground(ColorScheme.BACKGROUND);
    }

    private void initializeComponents() {
        titleField = new JTextField(30);
        titleField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        titleField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ColorScheme.BORDER_LIGHT, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));

        descriptionArea = new JTextArea(5, 30);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        descriptionArea.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        priorityCombo = new JComboBox<>(TaskPriority.values());
        priorityCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        statusCombo = new JComboBox<>(TaskStatus.values());
        statusCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        taskTypeCombo = new JComboBox<>(new String[] {
                "Normal", "Urgent", "Recurring", "Bug", "Feature", "Improvement"
        });
        taskTypeCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        // Date/time spinner
        SpinnerDateModel dateModel = new SpinnerDateModel();
        dueDateSpinner = new JSpinner(dateModel);
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dueDateSpinner, "yyyy-MM-dd HH:mm");
        dueDateSpinner.setEditor(dateEditor);
        dueDateSpinner.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    }

    private void layoutComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));
        mainPanel.setBackground(ColorScheme.BACKGROUND);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        // Header panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ColorScheme.PRIMARY);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel headerLabel = new JLabel(getTitle());
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel, BorderLayout.WEST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Form panel with card style
        JPanel formCard = new JPanel(new GridBagLayout());
        formCard.setBackground(Color.WHITE);
        formCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 8, 8, 8);

        // Title
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        JLabel titleLabel = createFieldLabel("Title:");
        formCard.add(titleLabel, gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        formCard.add(titleField, gbc);

        // Description
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        JLabel descLabel = createFieldLabel("Description:");
        formCard.add(descLabel, gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        JScrollPane descScroll = new JScrollPane(descriptionArea);
        descScroll.setBorder(BorderFactory.createLineBorder(ColorScheme.BORDER_LIGHT, 1));
        formCard.add(descScroll, gbc);

        // Priority
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JLabel priorityLabel = createFieldLabel("Priority:");
        formCard.add(priorityLabel, gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        formCard.add(priorityCombo, gbc);

        // Status
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        JLabel statusLabel = createFieldLabel("Status:");
        formCard.add(statusLabel, gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        formCard.add(statusCombo, gbc);

        // Task Type
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0;
        JLabel typeLabel = createFieldLabel("Type:");
        formCard.add(typeLabel, gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        formCard.add(taskTypeCombo, gbc);

        // Due Date
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.weightx = 0;
        JLabel dateLabel = createFieldLabel("Due Date:");
        formCard.add(dateLabel, gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        formCard.add(dueDateSpinner, gbc);

        mainPanel.add(formCard, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        buttonPanel.setBackground(ColorScheme.BACKGROUND);
        buttonPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, ColorScheme.BORDER_LIGHT));

        ModernButton okButton = new ModernButton("Save", ColorScheme.SUCCESS);
        ModernButton cancelButton = new ModernButton("Cancel", ColorScheme.TEXT_SECONDARY);

        okButton.addActionListener(e -> {
            if (validateInput()) {
                confirmed = true;
                dispose();
            }
        });

        cancelButton.addActionListener(e -> {
            confirmed = false;
            dispose();
        });

        buttonPanel.add(cancelButton);
        buttonPanel.add(okButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(ColorScheme.TEXT_PRIMARY);
        return label;
    }

    private boolean validateInput() {
        if (titleField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Title cannot be empty",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    // Getters
    public String getTaskTitle() {
        return titleField.getText().trim();
    }

    public String getTaskDescription() {
        return descriptionArea.getText().trim();
    }

    public TaskPriority getTaskPriority() {
        return (TaskPriority) priorityCombo.getSelectedItem();
    }

    public TaskStatus getTaskStatus() {
        return (TaskStatus) statusCombo.getSelectedItem();
    }

    public String getTaskType() {
        return (String) taskTypeCombo.getSelectedItem();
    }

    public LocalDateTime getDueDate() {
        java.util.Date date = (java.util.Date) dueDateSpinner.getValue();
        return LocalDateTime.ofInstant(date.toInstant(), java.time.ZoneId.systemDefault());
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    // Setters for editing
    public void setTaskTitle(String title) {
        titleField.setText(title);
    }

    public void setTaskDescription(String description) {
        descriptionArea.setText(description);
    }

    public void setTaskPriority(TaskPriority priority) {
        priorityCombo.setSelectedItem(priority);
    }

    public void setTaskStatus(TaskStatus status) {
        statusCombo.setSelectedItem(status);
    }

    public void setTaskType(String type) {
        taskTypeCombo.setSelectedItem(type);
    }

    public void setDueDate(LocalDateTime dateTime) {
        java.util.Date date = java.util.Date.from(dateTime.atZone(java.time.ZoneId.systemDefault()).toInstant());
        dueDateSpinner.setValue(date);
    }
}
