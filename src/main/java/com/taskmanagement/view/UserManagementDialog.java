package com.taskmanagement.view;

import com.taskmanagement.factory.UserRoleFactory;
import com.taskmanagement.model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Dialog for managing users (Admin, Developer, Tester).
 */
public class UserManagementDialog extends JDialog {
    private JTable userTable;
    private DefaultTableModel tableModel;
    private final List<User> users;

    public UserManagementDialog(Frame owner) {
        super(owner, "User Management", true);
        this.users = new ArrayList<>();
        initializeComponents();
        setSize(900, 600);
        setLocationRelativeTo(owner);
    }

    private void initializeComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));
        mainPanel.setBackground(ColorScheme.BACKGROUND);

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ColorScheme.PRIMARY);
        headerPanel.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel headerLabel = new JLabel("User Management");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel, BorderLayout.WEST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Table
        String[] columns = { "User ID", "Name", "Email", "Role", "Status" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        userTable = new JTable(tableModel);
        userTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        userTable.setRowHeight(35);
        userTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        userTable.getTableHeader().setBackground(ColorScheme.PRIMARY);
        userTable.getTableHeader().setForeground(Color.WHITE);
        userTable.getTableHeader().setOpaque(true);
        userTable.getTableHeader().setReorderingAllowed(false);
        userTable.setSelectionBackground(ColorScheme.PRIMARY_LIGHT);
        userTable.setGridColor(ColorScheme.BORDER_LIGHT);

        // Custom header renderer
        userTable.getTableHeader().setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = new JLabel(value != null ? value.toString() : "");
                label.setFont(new Font("Segoe UI", Font.BOLD, 13));
                label.setForeground(Color.WHITE);
                label.setBackground(ColorScheme.PRIMARY);
                label.setOpaque(true);
                label.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
                label.setHorizontalAlignment(JLabel.LEFT);
                return label;
            }
        });

        JScrollPane scrollPane = new JScrollPane(userTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(tablePanel, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        buttonPanel.setBackground(ColorScheme.BACKGROUND);
        buttonPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, ColorScheme.BORDER_LIGHT));

        ModernButton addAdminButton = new ModernButton("Add Admin", ColorScheme.DANGER);
        ModernButton addDevButton = new ModernButton("Add Developer", ColorScheme.SUCCESS);
        ModernButton addTesterButton = new ModernButton("Add Tester", ColorScheme.WARNING);
        ModernButton removeButton = new ModernButton("Remove User", ColorScheme.TEXT_SECONDARY);
        ModernButton closeButton = new ModernButton("Close", ColorScheme.TEXT_SECONDARY);

        addAdminButton.addActionListener(e -> addUser("ADMIN"));
        addDevButton.addActionListener(e -> addUser("DEVELOPER"));
        addTesterButton.addActionListener(e -> addUser("TESTER"));
        removeButton.addActionListener(e -> removeSelectedUser());
        closeButton.addActionListener(e -> dispose());

        buttonPanel.add(addAdminButton);
        buttonPanel.add(addDevButton);
        buttonPanel.add(addTesterButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(closeButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
        loadSampleUsers();
    }

    private void loadSampleUsers() {
        users.add(UserRoleFactory.createAdmin("ADM001", "Alice Johnson", "alice@company.com"));
        users.add(UserRoleFactory.createDeveloper("DEV001", "Bob Smith", "bob@company.com", "Java", "Backend"));
        users.add(UserRoleFactory.createTester("TST001", "Carol Martinez", "carol@company.com", "Automation"));
        refreshTable();
    }

    private void addUser(String role) {
        JTextField nameField = new JTextField(20);
        JTextField emailField = new JTextField(20);
        JTextField userIdField = new JTextField(10);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(new JLabel("User ID:"));
        panel.add(userIdField);
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);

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

            User user = UserRoleFactory.createUserFromString(role, userId, name, email);
            users.add(user);
            refreshTable();

            JOptionPane.showMessageDialog(this,
                    "User " + name + " (" + role + ") added successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void removeSelectedUser() {
        int selectedRow = userTable.getSelectedRow();
        if (selectedRow >= 0) {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to remove this user?",
                    "Confirm Deletion",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                users.remove(selectedRow);
                refreshTable();
            }
        } else {
            JOptionPane.showMessageDialog(this,
                    "Please select a user to remove.",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (User user : users) {
            tableModel.addRow(new Object[] {
                    user.getUserId(),
                    user.getName(),
                    user.getEmail(),
                    user.getRole(),
                    user.isActive() ? "Active" : "Inactive"
            });
        }
    }

    public List<User> getUsers() {
        return new ArrayList<>(users);
    }
}
