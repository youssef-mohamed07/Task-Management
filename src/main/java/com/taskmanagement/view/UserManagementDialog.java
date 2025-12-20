package com.taskmanagement.view;

import com.taskmanagement.factory.UserRoleFactory;
import com.taskmanagement.model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Dialog for managing users.
 */
public class UserManagementDialog extends BaseDialog {
    private JTable userTable;
    private DefaultTableModel tableModel;
    private final List<User> users;

    public UserManagementDialog(Frame owner) {
        super(owner, "User Management", 900, 600);
        this.users = new ArrayList<>();
        initializeComponents();
        loadSampleUsers();
    }

    private void initializeComponents() {
        setupTable();
        setupButtons();
    }

    private void setupTable() {
        String[] columns = {"User ID", "Name", "Email", "Role", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        userTable = new JTable(tableModel);
        userTable.setFont(UIConstants.FONT_PLAIN);
        userTable.setRowHeight(UIConstants.ROW_HEIGHT_LARGE);
        userTable.setShowGrid(false);
        userTable.setIntercellSpacing(new Dimension(0, 0));
        userTable.setSelectionBackground(ColorScheme.TABLE_SELECTED);
        userTable.setBackground(Color.WHITE);

        userTable.setDefaultRenderer(Object.class, new UserTableCellRenderer());
        TableHelper.setupHeader(userTable);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createEmptyBorder(
            UIConstants.PADDING_MEDIUM, UIConstants.PADDING_MEDIUM, 0, UIConstants.PADDING_MEDIUM
        ));
        tablePanel.add(createStyledScrollPane(userTable), BorderLayout.CENTER);

        contentPanel.add(tablePanel, BorderLayout.CENTER);
    }

    private void setupButtons() {
        ModernButton addAdminBtn = new ModernButton("Add Admin", ColorScheme.DANGER);
        ModernButton addDevBtn = new ModernButton("Add Developer", ColorScheme.SUCCESS);
        ModernButton addTesterBtn = new ModernButton("Add Tester", ColorScheme.WARNING);
        ModernButton removeBtn = new ModernButton("Remove", ColorScheme.PRIMARY_MEDIUM);

        addAdminBtn.addActionListener(e -> addUser("ADMIN"));
        addDevBtn.addActionListener(e -> addUser("DEVELOPER"));
        addTesterBtn.addActionListener(e -> addUser("TESTER"));
        removeBtn.addActionListener(e -> removeSelectedUser());

        addButton(addAdminBtn);
        addButton(addDevBtn);
        addButton(addTesterBtn);
        addButtonSpacer();
        addButton(removeBtn);
        addButton(createCloseButton());
    }

    private void loadSampleUsers() {
        users.add(UserRoleFactory.createAdmin("ADM001", "Alice Johnson", "alice@company.com"));
        users.add(UserRoleFactory.createDeveloper("DEV001", "Bob Smith", "bob@company.com", "Java", "Backend"));
        users.add(UserRoleFactory.createTester("TST001", "Carol Martinez", "carol@company.com", "Automation"));
        refreshTable();
    }

    private void addUser(String role) {
        JTextField userIdField = new JTextField(15);
        JTextField nameField = new JTextField(20);
        JTextField emailField = new JTextField(20);

        styleTextField(userIdField);
        styleTextField(nameField);
        styleTextField(emailField);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 6, 6, 6);

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(createFormLabel("User ID:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(userIdField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(createFormLabel("Name:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panel.add(createFormLabel("Email:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(emailField, gbc);

        int result = JOptionPane.showConfirmDialog(
                this, panel, "Add New " + role,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String userId = userIdField.getText().trim();
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();

            if (userId.isEmpty() || name.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required!",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            User user = UserRoleFactory.create(role, userId, name, email);
            users.add(user);
            refreshTable();

            NotificationToast.showSuccess("User " + name + " added successfully!");
        }
    }

    private void removeSelectedUser() {
        int selectedRow = userTable.getSelectedRow();
        if (selectedRow >= 0) {
            String userName = users.get(selectedRow).getName();
            int confirm = JOptionPane.showConfirmDialog(
                    this, "Remove user \"" + userName + "\"?",
                    "Confirm Deletion", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                users.remove(selectedRow);
                refreshTable();
                NotificationToast.showWarning("User removed");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a user to remove.",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (User user : users) {
            tableModel.addRow(new Object[]{
                user.getUserId(), user.getName(), user.getEmail(),
                user.getRole(), user.isActive() ? "Active" : "Inactive"
            });
        }
        setCountText(users.size() + " user" + (users.size() != 1 ? "s" : ""));
    }

    public List<User> getUsers() {
        return new ArrayList<>(users);
    }

    private static class UserTableCellRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            JLabel cell = (JLabel) super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column);

            cell.setBorder(UIConstants.createCellPadding());
            cell.setFont(UIConstants.FONT_PLAIN);

            if (!isSelected) {
                cell.setBackground(row % 2 == 0 ? Color.WHITE : ColorScheme.TABLE_ALT_ROW);
            }

            if (column == 3 && value != null) {
                styleRoleCell(cell, value.toString(), isSelected);
            } else if (column == 4 && value != null) {
                styleStatusCell(cell, value.toString(), isSelected);
            }

            return cell;
        }

        private void styleRoleCell(JLabel cell, String role, boolean isSelected) {
            cell.setFont(UIConstants.FONT_BOLD_SMALL);
            cell.setHorizontalAlignment(SwingConstants.CENTER);

            if (isSelected) return;

            switch (role) {
                case "Admin" -> { cell.setBackground(ColorScheme.DANGER_LIGHT); cell.setForeground(ColorScheme.DANGER); }
                case "Developer" -> { cell.setBackground(ColorScheme.SUCCESS_LIGHT); cell.setForeground(ColorScheme.SUCCESS); }
                case "Tester" -> { cell.setBackground(ColorScheme.WARNING_LIGHT); cell.setForeground(ColorScheme.WARNING); }
            }
        }

        private void styleStatusCell(JLabel cell, String status, boolean isSelected) {
            cell.setFont(UIConstants.FONT_BOLD_SMALL);
            cell.setHorizontalAlignment(SwingConstants.CENTER);

            if (isSelected) return;

            if ("Active".equals(status)) {
                cell.setBackground(ColorScheme.SUCCESS_LIGHT);
                cell.setForeground(ColorScheme.SUCCESS);
            } else {
                cell.setBackground(new Color(240, 242, 245));
                cell.setForeground(ColorScheme.TEXT_MUTED);
            }
        }
    }
}
