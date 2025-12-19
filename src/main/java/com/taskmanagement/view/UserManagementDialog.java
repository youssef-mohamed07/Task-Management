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
 * Modern dialog for managing users.
 */
public class UserManagementDialog extends JDialog {
    private JTable userTable;
    private DefaultTableModel tableModel;
    private final List<User> users;
    private JLabel countLabel;

    public UserManagementDialog(Frame owner) {
        super(owner, "User Management", true);
        this.users = new ArrayList<>();
        initializeComponents();
        setSize(900, 600);
        setLocationRelativeTo(owner);
        setResizable(false);
    }

    private void initializeComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));
        mainPanel.setBackground(ColorScheme.BACKGROUND);

        // Header with gradient
        JPanel headerPanel = new JPanel(new BorderLayout()) {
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
        headerPanel.setBorder(BorderFactory.createEmptyBorder(22, 28, 22, 28));

        JLabel headerLabel = new JLabel("User Management");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headerLabel.setForeground(Color.WHITE);

        countLabel = new JLabel("0 users");
        countLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        countLabel.setForeground(new Color(200, 210, 220));

        headerPanel.add(headerLabel, BorderLayout.WEST);
        headerPanel.add(countLabel, BorderLayout.EAST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Table
        String[] columns = { "User ID", "Name", "Email", "Role", "Status" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        userTable = new JTable(tableModel);
        userTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        userTable.setRowHeight(48);
        userTable.setShowGrid(false);
        userTable.setIntercellSpacing(new Dimension(0, 0));
        userTable.setSelectionBackground(ColorScheme.TABLE_SELECTED);
        userTable.setBackground(Color.WHITE);

        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel cell = (JLabel) super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                cell.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
                cell.setFont(new Font("Segoe UI", Font.PLAIN, 13));

                if (!isSelected) {
                    cell.setBackground(row % 2 == 0 ? Color.WHITE : ColorScheme.TABLE_ALT_ROW);
                }

                // Style Role column
                if (column == 3 && value != null) {
                    String role = value.toString();
                    cell.setFont(new Font("Segoe UI", Font.BOLD, 12));
                    cell.setHorizontalAlignment(SwingConstants.CENTER);

                    switch (role) {
                        case "Admin":
                            cell.setBackground(isSelected ? ColorScheme.TABLE_SELECTED : ColorScheme.DANGER_LIGHT);
                            cell.setForeground(ColorScheme.DANGER);
                            break;
                        case "Developer":
                            cell.setBackground(isSelected ? ColorScheme.TABLE_SELECTED : ColorScheme.SUCCESS_LIGHT);
                            cell.setForeground(ColorScheme.SUCCESS);
                            break;
                        case "Tester":
                            cell.setBackground(isSelected ? ColorScheme.TABLE_SELECTED : ColorScheme.WARNING_LIGHT);
                            cell.setForeground(ColorScheme.WARNING);
                            break;
                    }
                }

                // Style Status column
                if (column == 4 && value != null) {
                    String status = value.toString();
                    cell.setFont(new Font("Segoe UI", Font.BOLD, 12));
                    cell.setHorizontalAlignment(SwingConstants.CENTER);

                    if ("Active".equals(status)) {
                        cell.setBackground(isSelected ? ColorScheme.TABLE_SELECTED : ColorScheme.SUCCESS_LIGHT);
                        cell.setForeground(ColorScheme.SUCCESS);
                    } else {
                        cell.setBackground(isSelected ? ColorScheme.TABLE_SELECTED : new Color(240, 242, 245));
                        cell.setForeground(ColorScheme.TEXT_MUTED);
                    }
                }

                return cell;
            }
        };

        for (int i = 0; i < columns.length; i++) {
            userTable.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }

        userTable.getTableHeader().setDefaultRenderer((table, value, isSelected, hasFocus, row, column) -> {
            JLabel label = new JLabel(value != null ? value.toString() : "");
            label.setFont(new Font("Segoe UI", Font.BOLD, 13));
            label.setForeground(Color.WHITE);
            label.setBackground(ColorScheme.TABLE_HEADER);
            label.setOpaque(true);
            label.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
            return label;
        });
        userTable.getTableHeader().setPreferredSize(new Dimension(0, 48));
        userTable.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(userTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createEmptyBorder(16, 16, 0, 16));
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(tablePanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(ColorScheme.BACKGROUND);
        buttonPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, ColorScheme.BORDER_LIGHT),
            BorderFactory.createEmptyBorder(16, 20, 16, 20)
        ));

        ModernButton addAdminBtn = new ModernButton("Add Admin", ColorScheme.DANGER);
        ModernButton addDevBtn = new ModernButton("Add Developer", ColorScheme.SUCCESS);
        ModernButton addTesterBtn = new ModernButton("Add Tester", ColorScheme.WARNING);
        ModernButton removeBtn = new ModernButton("Remove", ColorScheme.PRIMARY_MEDIUM);
        ModernButton closeBtn = new ModernButton("Close", ColorScheme.PRIMARY_MEDIUM);

        addAdminBtn.addActionListener(e -> addUser("ADMIN"));
        addDevBtn.addActionListener(e -> addUser("DEVELOPER"));
        addTesterBtn.addActionListener(e -> addUser("TESTER"));
        removeBtn.addActionListener(e -> removeSelectedUser());
        closeBtn.addActionListener(e -> dispose());

        buttonPanel.add(addAdminBtn);
        buttonPanel.add(addDevBtn);
        buttonPanel.add(addTesterBtn);
        buttonPanel.add(Box.createHorizontalStrut(20));
        buttonPanel.add(removeBtn);
        buttonPanel.add(closeBtn);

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
        panel.add(createLabel("User ID:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(userIdField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(createLabel("Name:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panel.add(createLabel("Email:"), gbc);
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

            User user = UserRoleFactory.createUserFromString(role, userId, name, email);
            users.add(user);
            refreshTable();

            NotificationToast.showSuccess("User " + name + " added successfully!");
        }
    }

    private void styleTextField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ColorScheme.BORDER, 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(ColorScheme.TEXT_SECONDARY);
        return label;
    }

    private void removeSelectedUser() {
        int selectedRow = userTable.getSelectedRow();
        if (selectedRow >= 0) {
            String userName = users.get(selectedRow).getName();
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Remove user \"" + userName + "\"?",
                    "Confirm Deletion",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                users.remove(selectedRow);
                refreshTable();
                NotificationToast.showWarning("User removed");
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
        countLabel.setText(users.size() + " user" + (users.size() != 1 ? "s" : ""));
    }

    public List<User> getUsers() {
        return new ArrayList<>(users);
    }
}
