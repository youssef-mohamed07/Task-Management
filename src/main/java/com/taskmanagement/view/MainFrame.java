package com.taskmanagement.view;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;

/**
 * Main application window (MVC View) - Modern UI Edition.
 */
public class MainFrame extends JFrame {
    private JTable taskTable;
    private TaskTableModel tableModel;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton undoButton;
    private JButton redoButton;
    private JComboBox<String> sortComboBox;
    private JComboBox<String> filterComboBox;
    private JLabel statusLabel;
    private JLabel taskCountLabel;

    public MainFrame() {
        setTitle("Task Management Pro - Design Patterns Showcase");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 720);
        setLocationRelativeTo(null);

        // Set application background
        getContentPane().setBackground(ColorScheme.BACKGROUND);

        initializeMenuBar();
        initializeComponents();
        layoutComponents();
    }

    private void initializeMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(ColorScheme.PRIMARY);
        menuBar.setOpaque(true);
        menuBar.setBorderPainted(false);

        // File Menu
        JMenu fileMenu = createMenu("File");
        JMenuItem exitItem = createMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);

        // Users Menu
        JMenu usersMenu = createMenu("Users");
        JMenuItem manageUsersItem = createMenuItem("Manage Users");
        manageUsersItem.addActionListener(e -> showUserManagement());
        usersMenu.add(manageUsersItem);
        menuBar.add(usersMenu);

        // Notifications Menu
        JMenu notificationsMenu = createMenu("Notifications");
        JMenuItem viewNotificationsItem = createMenuItem("View History");
        viewNotificationsItem.addActionListener(e -> showNotifications());
        notificationsMenu.add(viewNotificationsItem);
        menuBar.add(notificationsMenu);

        // Help Menu
        JMenu helpMenu = createMenu("Help");
        JMenuItem aboutItem = createMenuItem("About");
        aboutItem.addActionListener(e -> showAbout());
        helpMenu.add(aboutItem);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    private JMenu createMenu(String text) {
        JMenu menu = new JMenu(text);
        menu.setForeground(Color.WHITE);
        menu.setFont(new Font("Segoe UI", Font.BOLD, 13));
        return menu;
    }

    private JMenuItem createMenuItem(String text) {
        JMenuItem item = new JMenuItem(text);
        item.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        return item;
    }

    private void showUserManagement() {
        UserManagementDialog dialog = new UserManagementDialog(this);
        dialog.setVisible(true);
    }

    private void showNotifications() {
        NotificationPanel panel = new NotificationPanel(this);
        panel.setVisible(true);
    }

    private void showAbout() {
        String message = "Task Management Pro\n\n" +
                "A modern task management system demonstrating:\n" +
                "• Singleton Pattern (TaskManager, NotificationSystem)\n" +
                "• Factory Pattern (TaskFactory, UserRoleFactory)\n" +
                "• Observer Pattern (TaskObserver)\n" +
                "• Strategy Pattern (Sorting/Filtering)\n" +
                "• Command Pattern (Undo/Redo)\n" +
                "• Decorator Pattern (Task Behaviors)\n" +
                "• MVC Pattern (Architecture)\n\n" +
                "© 2025 Task Management Pro";

        JOptionPane.showMessageDialog(this, message, "About",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void initializeComponents() {
        // Table with modern styling
        tableModel = new TaskTableModel();
        taskTable = new JTable(tableModel);
        taskTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taskTable.setRowHeight(35);
        taskTable.setShowGrid(false);
        taskTable.setIntercellSpacing(new Dimension(0, 0));
        taskTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        taskTable.setSelectionBackground(ColorScheme.TABLE_SELECTED);
        taskTable.setSelectionForeground(ColorScheme.TEXT_PRIMARY);

        // Apply custom renderer
        CustomTableRenderer renderer = new CustomTableRenderer();
        for (int i = 0; i < taskTable.getColumnCount(); i++) {
            taskTable.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }

        // Column widths
        taskTable.getColumnModel().getColumn(0).setPreferredWidth(100);
        taskTable.getColumnModel().getColumn(1).setPreferredWidth(250);
        taskTable.getColumnModel().getColumn(2).setPreferredWidth(120);
        taskTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        taskTable.getColumnModel().getColumn(4).setPreferredWidth(100);
        taskTable.getColumnModel().getColumn(5).setPreferredWidth(150);

        // Modern table header with custom renderer
        JTableHeader header = taskTable.getTableHeader();
        header.setBackground(ColorScheme.TABLE_HEADER);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 40));
        header.setOpaque(true);
        header.setReorderingAllowed(false);

        // Custom header renderer to ensure text visibility
        header.setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = new JLabel(value != null ? value.toString() : "");
                label.setFont(new Font("Segoe UI", Font.BOLD, 13));
                label.setForeground(Color.WHITE);
                label.setBackground(ColorScheme.TABLE_HEADER);
                label.setOpaque(true);
                label.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
                label.setHorizontalAlignment(JLabel.LEFT);
                return label;
            }
        });

        // Modern buttons with colors
        addButton = new ModernButton("Add Task", ColorScheme.SUCCESS);
        editButton = new ModernButton("Edit", ColorScheme.PRIMARY);
        deleteButton = new ModernButton("Delete", ColorScheme.DANGER);
        undoButton = new ModernButton("Undo", new Color(189, 195, 199)); // Light gray
        redoButton = new ModernButton("Redo", new Color(189, 195, 199)); // Light gray

        // Styled ComboBoxes
        sortComboBox = createStyledComboBox(new String[] {
                "Sort by Date", "Sort by Priority", "Sort by Title", "Sort by Status"
        });

        filterComboBox = createStyledComboBox(new String[] {
                "All Tasks", "To Do", "In Progress", "Completed", "Cancelled"
        });

        // Status labels
        statusLabel = new JLabel("Ready");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 10));

        taskCountLabel = new JLabel("Tasks: 0");
        taskCountLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        taskCountLabel.setForeground(ColorScheme.TEXT_PRIMARY);
        taskCountLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 15));
    }

    private JComboBox<String> createStyledComboBox(String[] items) {
        JComboBox<String> comboBox = new JComboBox<>(items);
        comboBox.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        comboBox.setBackground(Color.WHITE);
        comboBox.setForeground(ColorScheme.TEXT_PRIMARY);
        comboBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return comboBox;
    }

    private void layoutComponents() {
        setLayout(new BorderLayout(0, 0));

        // Top toolbar panel with gradient background
        JPanel toolbarPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        toolbarPanel.setBackground(ColorScheme.TOOLBAR_BACKGROUND);
        toolbarPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, ColorScheme.PRIMARY),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));

        toolbarPanel.add(addButton);
        toolbarPanel.add(editButton);
        toolbarPanel.add(deleteButton);
        toolbarPanel.add(createSeparator());
        toolbarPanel.add(undoButton);
        toolbarPanel.add(redoButton);
        toolbarPanel.add(createSeparator());

        JLabel sortLabel = new JLabel("Sort:");
        sortLabel.setForeground(Color.WHITE);
        sortLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        toolbarPanel.add(sortLabel);
        toolbarPanel.add(sortComboBox);

        JLabel filterLabel = new JLabel("Filter:");
        filterLabel.setForeground(Color.WHITE);
        filterLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        toolbarPanel.add(filterLabel);
        toolbarPanel.add(filterComboBox);

        toolbarPanel.add(createSeparator());

        // Add Users and Notifications buttons
        ModernButton usersButton = new ModernButton("Users", ColorScheme.PRIMARY);
        usersButton.addActionListener(e -> showUserManagement());
        toolbarPanel.add(usersButton);

        ModernButton notifButton = new ModernButton("Notifications", ColorScheme.WARNING);
        notifButton.addActionListener(e -> showNotifications());
        toolbarPanel.add(notifButton);

        add(toolbarPanel, BorderLayout.NORTH);

        // Center - Table with modern card style
        JPanel centerPanel = new JPanel(new BorderLayout(0, 0));
        centerPanel.setBackground(ColorScheme.BACKGROUND);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(taskTable);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ColorScheme.BORDER_LIGHT, 1),
                BorderFactory.createEmptyBorder(0, 0, 0, 0)));
        scrollPane.getViewport().setBackground(Color.WHITE);

        // Add title panel above table
        JPanel tableTitlePanel = new JPanel(new BorderLayout());
        tableTitlePanel.setBackground(Color.WHITE);
        tableTitlePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, ColorScheme.PRIMARY_LIGHT),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)));

        JLabel tableTitle = new JLabel("My Tasks");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        tableTitle.setForeground(ColorScheme.TEXT_PRIMARY);
        tableTitlePanel.add(tableTitle, BorderLayout.WEST);
        tableTitlePanel.add(taskCountLabel, BorderLayout.EAST);

        centerPanel.add(tableTitlePanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // Bottom - Modern status bar
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBackground(ColorScheme.SIDEBAR_BACKGROUND);
        statusPanel.setBorder(BorderFactory.createMatteBorder(2, 0, 0, 0, ColorScheme.PRIMARY));
        statusPanel.add(statusLabel, BorderLayout.WEST);

        JLabel copyrightLabel = new JLabel("© 2025 Task Management Pro");
        copyrightLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        copyrightLabel.setForeground(ColorScheme.TEXT_SECONDARY);
        copyrightLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 15));
        statusPanel.add(copyrightLabel, BorderLayout.EAST);

        add(statusPanel, BorderLayout.SOUTH);

        // Side panel with modern design pattern cards
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(ColorScheme.SIDEBAR_BACKGROUND);
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 2, 0, 0, ColorScheme.PRIMARY),
                BorderFactory.createEmptyBorder(20, 15, 20, 15)));
        infoPanel.setPreferredSize(new Dimension(280, 0));

        JLabel patternsTitle = new JLabel("Design Patterns");
        patternsTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        patternsTitle.setForeground(Color.WHITE);
        patternsTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        patternsTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        infoPanel.add(patternsTitle);

        String[] patterns = {
                "1. Singleton",
                "   TaskManager",
                "2. Factory",
                "   TaskFactory",
                "3. Observer",
                "   TaskObserver",
                "4. Strategy",
                "   Sort/Filter",
                "5. Command",
                "   Undo/Redo",
                "6. Decorator",
                "   Task Behaviors",
                "7. MVC",
                "   Architecture"
        };

        for (int i = 0; i < patterns.length; i++) {
            JLabel label = new JLabel(patterns[i]);
            if (i % 2 == 0) {
                label.setFont(new Font("Segoe UI", Font.BOLD, 13));
                label.setForeground(ColorScheme.PRIMARY_LIGHT);
                label.setBorder(BorderFactory.createEmptyBorder(10, 0, 2, 0));
            } else {
                label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                label.setForeground(new Color(189, 195, 199));
                label.setBorder(BorderFactory.createEmptyBorder(0, 10, 5, 0));
            }
            label.setAlignmentX(Component.LEFT_ALIGNMENT);
            infoPanel.add(label);
        }

        add(infoPanel, BorderLayout.EAST);
    }

    private Component createSeparator() {
        JSeparator separator = new JSeparator(SwingConstants.VERTICAL);
        separator.setPreferredSize(new Dimension(2, 30));
        separator.setForeground(ColorScheme.TEXT_SECONDARY);
        return separator;
    }

    // Getters for components (used by controller)
    public JTable getTaskTable() {
        return taskTable;
    }

    public TaskTableModel getTableModel() {
        return tableModel;
    }

    public JButton getAddButton() {
        return addButton;
    }

    public JButton getEditButton() {
        return editButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }

    public JButton getUndoButton() {
        return undoButton;
    }

    public JButton getRedoButton() {
        return redoButton;
    }

    public JComboBox<String> getSortComboBox() {
        return sortComboBox;
    }

    public JComboBox<String> getFilterComboBox() {
        return filterComboBox;
    }

    public void setStatusText(String text) {
        statusLabel.setText(text);
    }

    public void updateButtonStates(boolean canUndo, boolean canRedo) {
        undoButton.setEnabled(canUndo);
        redoButton.setEnabled(canRedo);
    }

    public void updateTaskCount(int count) {
        taskCountLabel.setText("Tasks: " + count);
    }
}
