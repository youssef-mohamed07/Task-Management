package com.taskmanagement.view;

import javax.swing.*;
import java.awt.*;

/**
 * Main application window (MVC View).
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
        setTitle("Taskify");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1400, 800);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1100, 700));

        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");

        getContentPane().setBackground(ColorScheme.BACKGROUND);

        initializeComponents();
        layoutComponents();
    }

    private void initializeComponents() {
        tableModel = new TaskTableModel();
        taskTable = new JTable(tableModel);
        taskTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taskTable.setRowHeight(50);
        taskTable.setShowGrid(false);
        taskTable.setIntercellSpacing(new Dimension(0, 0));
        taskTable.setFont(UIConstants.FONT_PLAIN_MEDIUM);
        taskTable.setSelectionBackground(ColorScheme.TABLE_SELECTED);
        taskTable.setSelectionForeground(ColorScheme.TEXT_PRIMARY);
        taskTable.setBackground(Color.WHITE);
        taskTable.setFillsViewportHeight(true);

        CustomTableRenderer renderer = new CustomTableRenderer();
        for (int i = 0; i < taskTable.getColumnCount(); i++) {
            taskTable.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }

        taskTable.getColumnModel().getColumn(0).setPreferredWidth(100);
        taskTable.getColumnModel().getColumn(1).setPreferredWidth(300);
        taskTable.getColumnModel().getColumn(2).setPreferredWidth(120);
        taskTable.getColumnModel().getColumn(3).setPreferredWidth(130);
        taskTable.getColumnModel().getColumn(4).setPreferredWidth(100);
        taskTable.getColumnModel().getColumn(5).setPreferredWidth(160);

        TableHelper.setupHeader(taskTable);

        addButton = new ModernButton("Add Task", ColorScheme.SUCCESS);
        editButton = new ModernButton("Edit", ColorScheme.PRIMARY_LIGHT);
        deleteButton = new ModernButton("Delete", ColorScheme.DANGER);
        undoButton = new ModernButton("Undo", ColorScheme.PRIMARY_MEDIUM);
        redoButton = new ModernButton("Redo", ColorScheme.PRIMARY_MEDIUM);

        sortComboBox = createStyledComboBox(new String[]{
            "Sort by Date", "Sort by Priority", "Sort by Title", "Sort by Status"
        });

        filterComboBox = createStyledComboBox(new String[]{
            "All Tasks", "To Do", "In Progress", "Completed", "Cancelled"
        });

        statusLabel = new JLabel("Ready");
        statusLabel.setFont(UIConstants.FONT_PLAIN);
        statusLabel.setForeground(ColorScheme.TEXT_MUTED);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(
            UIConstants.PADDING_SMALL, UIConstants.PADDING_LARGE, UIConstants.PADDING_SMALL, 10
        ));

        taskCountLabel = new JLabel("0 Tasks");
        taskCountLabel.setFont(UIConstants.FONT_BOLD_MEDIUM);
        taskCountLabel.setForeground(ColorScheme.TEXT_SECONDARY);
    }

    private JComboBox<String> createStyledComboBox(String[] items) {
        JComboBox<String> comboBox = new JComboBox<>(items);
        comboBox.setFont(UIConstants.FONT_PLAIN);
        comboBox.setBackground(Color.WHITE);
        comboBox.setForeground(ColorScheme.TEXT_PRIMARY);
        comboBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        comboBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ColorScheme.BORDER_LIGHT, 1),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        comboBox.setPreferredSize(new Dimension(UIConstants.COMBO_WIDTH, UIConstants.BUTTON_HEIGHT));
        return comboBox;
    }

    private void layoutComponents() {
        setLayout(new BorderLayout(0, 0));
        add(createToolbar(), BorderLayout.NORTH);
        add(createContentPanel(), BorderLayout.CENTER);
        add(createStatusBar(), BorderLayout.SOUTH);
    }

    private JPanel createToolbar() {
        JPanel toolbarPanel = new JPanel(new BorderLayout());
        toolbarPanel.setBackground(ColorScheme.TOOLBAR_BACKGROUND);
        toolbarPanel.setBorder(BorderFactory.createEmptyBorder(
            UIConstants.PADDING_NORMAL, UIConstants.PADDING_LARGE,
            UIConstants.PADDING_NORMAL, UIConstants.PADDING_LARGE
        ));

        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        leftPanel.setOpaque(false);

        JLabel titleLabel = new JLabel("Taskify");
        titleLabel.setFont(new Font(UIConstants.FONT_FAMILY, Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        leftPanel.add(titleLabel);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightPanel.setOpaque(false);

        ModernButton usersBtn = new ModernButton("Users", ColorScheme.PRIMARY_MEDIUM);
        ModernButton notifBtn = new ModernButton("Notifications", ColorScheme.PRIMARY_MEDIUM);
        ModernButton aboutBtn = new ModernButton("About", ColorScheme.PRIMARY_MEDIUM);

        usersBtn.addActionListener(e -> showUserManagement());
        notifBtn.addActionListener(e -> showNotifications());
        aboutBtn.addActionListener(e -> showAbout());

        rightPanel.add(usersBtn);
        rightPanel.add(notifBtn);
        rightPanel.add(aboutBtn);

        toolbarPanel.add(leftPanel, BorderLayout.WEST);
        toolbarPanel.add(rightPanel, BorderLayout.EAST);

        return toolbarPanel;
    }

    private JPanel createContentPanel() {
        JPanel contentPanel = new JPanel(new BorderLayout(0, 0));
        contentPanel.setBackground(ColorScheme.BACKGROUND);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(
            UIConstants.PADDING_LARGE, UIConstants.PADDING_LARGE,
            UIConstants.PADDING_LARGE, UIConstants.PADDING_LARGE
        ));

        JPanel mainCard = new JPanel(new BorderLayout());
        mainCard.setBackground(Color.WHITE);
        mainCard.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(UIConstants.CORNER_RADIUS, ColorScheme.BORDER_LIGHT),
            BorderFactory.createEmptyBorder(0, 0, 0, 0)
        ));

        mainCard.add(createActionBar(), BorderLayout.NORTH);
        mainCard.add(createTableCard(), BorderLayout.CENTER);

        contentPanel.add(mainCard, BorderLayout.CENTER);
        contentPanel.add(new SidePanel(), BorderLayout.EAST);

        return contentPanel;
    }

    private JPanel createActionBar() {
        JPanel actionBar = new JPanel(new BorderLayout());
        actionBar.setBackground(Color.WHITE);
        actionBar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, ColorScheme.BORDER_LIGHT),
            UIConstants.createPanelPadding()
        ));

        JPanel leftActions = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        leftActions.setOpaque(false);
        leftActions.add(addButton);
        leftActions.add(editButton);
        leftActions.add(deleteButton);
        leftActions.add(createVerticalSeparator());
        leftActions.add(undoButton);
        leftActions.add(redoButton);

        JPanel rightActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        rightActions.setOpaque(false);

        JLabel sortLabel = new JLabel("Sort:");
        sortLabel.setFont(UIConstants.FONT_PLAIN);
        sortLabel.setForeground(ColorScheme.TEXT_SECONDARY);

        JLabel filterLabel = new JLabel("Filter:");
        filterLabel.setFont(UIConstants.FONT_PLAIN);
        filterLabel.setForeground(ColorScheme.TEXT_SECONDARY);

        rightActions.add(sortLabel);
        rightActions.add(sortComboBox);
        rightActions.add(Box.createHorizontalStrut(10));
        rightActions.add(filterLabel);
        rightActions.add(filterComboBox);

        actionBar.add(leftActions, BorderLayout.WEST);
        actionBar.add(rightActions, BorderLayout.EAST);

        return actionBar;
    }

    private JPanel createTableCard() {
        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(Color.WHITE);
        tableCard.setBorder(BorderFactory.createLineBorder(ColorScheme.BORDER_LIGHT, 1));

        JPanel tableHeader = new JPanel(new BorderLayout());
        tableHeader.setBackground(Color.WHITE);
        tableHeader.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, ColorScheme.BORDER_LIGHT),
            BorderFactory.createEmptyBorder(
                UIConstants.PADDING_LARGE, UIConstants.PADDING_XLARGE,
                UIConstants.PADDING_LARGE, UIConstants.PADDING_XLARGE
            )
        ));

        JLabel tableTitle = new JLabel("My Tasks");
        tableTitle.setFont(UIConstants.FONT_TITLE);
        tableTitle.setForeground(ColorScheme.TEXT_PRIMARY);

        tableHeader.add(tableTitle, BorderLayout.WEST);
        tableHeader.add(taskCountLabel, BorderLayout.EAST);

        JScrollPane scrollPane = new JScrollPane(taskTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);

        tableCard.add(tableHeader, BorderLayout.NORTH);
        tableCard.add(scrollPane, BorderLayout.CENTER);

        return tableCard;
    }

    private JPanel createStatusBar() {
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(ColorScheme.BACKGROUND_DARK);
        statusBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, ColorScheme.BORDER_LIGHT));

        statusBar.add(statusLabel, BorderLayout.WEST);

        JLabel copyrightLabel = new JLabel("Taskify 2025  ");
        copyrightLabel.setFont(UIConstants.FONT_PLAIN_SMALL);
        copyrightLabel.setForeground(ColorScheme.TEXT_MUTED);
        statusBar.add(copyrightLabel, BorderLayout.EAST);

        return statusBar;
    }

    private Component createVerticalSeparator() {
        JPanel sep = new JPanel();
        sep.setPreferredSize(new Dimension(1, 30));
        sep.setBackground(ColorScheme.BORDER_LIGHT);
        return sep;
    }

    private void showUserManagement() {
        new UserManagementDialog(this).setVisible(true);
    }

    private void showNotifications() {
        new NotificationPanel(this).setVisible(true);
    }

    private void showAbout() {
        String message = "Taskify\n\n" +
            "A modern task management system demonstrating:\n\n" +
            "- Singleton Pattern (TaskManager, NotificationSystem)\n" +
            "- Factory Pattern (TaskFactory, UserRoleFactory)\n" +
            "- Observer Pattern (TaskObserver)\n" +
            "- Strategy Pattern (Sorting/Filtering)\n" +
            "- Command Pattern (Undo/Redo)\n" +
            "- Decorator Pattern (Task Behaviors)\n" +
            "- MVC Pattern (Architecture)\n\n" +
            "Taskify 2025";

        JOptionPane.showMessageDialog(this, message, "About", JOptionPane.INFORMATION_MESSAGE);
    }

    public JTable getTaskTable() { return taskTable; }
    public TaskTableModel getTableModel() { return tableModel; }
    public JButton getAddButton() { return addButton; }
    public JButton getEditButton() { return editButton; }
    public JButton getDeleteButton() { return deleteButton; }
    public JButton getUndoButton() { return undoButton; }
    public JButton getRedoButton() { return redoButton; }
    public JComboBox<String> getSortComboBox() { return sortComboBox; }
    public JComboBox<String> getFilterComboBox() { return filterComboBox; }

    public void setStatusText(String text) {
        statusLabel.setText("  " + text);
    }

    public void updateButtonStates(boolean canUndo, boolean canRedo) {
        undoButton.setEnabled(canUndo);
        redoButton.setEnabled(canRedo);
    }

    public void updateTaskCount(int count) {
        taskCountLabel.setText(count + " Task" + (count != 1 ? "s" : ""));
    }

    static class RoundedBorder implements javax.swing.border.Border {
        private final int radius;
        private final Color color;

        RoundedBorder(int radius, Color color) {
            this.radius = radius;
            this.color = color;
        }

        public Insets getBorderInsets(Component c) {
            return new Insets(1, 1, 1, 1);
        }

        public boolean isBorderOpaque() {
            return false;
        }

        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            g2.dispose();
        }
    }
}
