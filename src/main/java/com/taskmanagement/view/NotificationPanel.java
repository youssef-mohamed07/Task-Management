package com.taskmanagement.view;

import com.taskmanagement.service.NotificationSystem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class NotificationPanel extends JDialog {

    private JTable notificationTable;
    private DefaultTableModel tableModel;
    private JLabel countLabel;
    private final NotificationSystem notificationSystem;

    public NotificationPanel(Frame owner) {
        super(owner, "Notification History", true);
        this.notificationSystem = NotificationSystem.getInstance();

        initializeComponents();

        setSize(700, 500);
        setLocationRelativeTo(owner);
        setResizable(false);
    }

    private void initializeComponents() {

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(ColorScheme.BACKGROUND);

        // ---------------- HEADER ----------------
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ColorScheme.PRIMARY);
        headerPanel.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel headerLabel = new JLabel("Notification History");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headerLabel.setForeground(Color.WHITE);

        countLabel = new JLabel("Total: 0");
        countLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        countLabel.setForeground(Color.WHITE);

        headerPanel.add(headerLabel, BorderLayout.WEST);
        headerPanel.add(countLabel, BorderLayout.EAST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // ---------------- TABLE ----------------
        String[] columns = { "#", "Time", "Message" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        notificationTable = new JTable(tableModel);
        notificationTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        notificationTable.setRowHeight(35);
        notificationTable.setBackground(Color.WHITE);
        notificationTable.setGridColor(new Color(230, 230, 230));

        // Header styling
        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
        headerRenderer.setOpaque(true);
        headerRenderer.setBackground(ColorScheme.PRIMARY);
        headerRenderer.setForeground(Color.WHITE);
        headerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        headerRenderer.setFont(new Font("Segoe UI", Font.BOLD, 13));

        for (int i = 0; i < columns.length; i++) {
            notificationTable.getColumnModel().getColumn(i).setHeaderRenderer(headerRenderer);
        }

        // Column sizes
        notificationTable.getColumnModel().getColumn(0).setMaxWidth(50);
        notificationTable.getColumnModel().getColumn(1).setMaxWidth(160);

        JScrollPane scrollPane = new JScrollPane(notificationTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // ---------------- BUTTONS ----------------
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        buttonPanel.setBackground(ColorScheme.BACKGROUND);
        buttonPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, ColorScheme.BORDER_LIGHT));

        ModernButton refreshBtn = new ModernButton("Refresh", ColorScheme.PRIMARY);
        ModernButton clearBtn = new ModernButton("Clear All", ColorScheme.DANGER);
        ModernButton closeBtn = new ModernButton("Close", ColorScheme.TEXT_SECONDARY);

        refreshBtn.addActionListener(e -> refreshNotifications());
        clearBtn.addActionListener(e -> clearNotifications());
        closeBtn.addActionListener(e -> dispose());

        buttonPanel.add(refreshBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(closeBtn);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);

        refreshNotifications();
    }

    // ---------------- LOGIC ----------------

    private void refreshNotifications() {
        List<String> notifications = notificationSystem.getNotificationLog();

        tableModel.setRowCount(0); // clear

        if (notifications.isEmpty()) {
            tableModel.addRow(new Object[] { "-", "-", "No notifications yet" });
            countLabel.setText("Total: 0");
            return;
        }

        int index = 1;

        for (int i = notifications.size() - 1; i >= 0; i--) {

            String entry = notifications.get(i);
            String time = "";
            String message = entry;

            // Try to parse: [time] message
            if (entry.startsWith("[") && entry.contains("]")) {
                int pos = entry.indexOf("]");
                time = entry.substring(1, pos);
                message = entry.substring(pos + 2);
            }

            tableModel.addRow(new Object[] {
                    index++,
                    time,
                    message
            });
        }

        countLabel.setText("Total: " + notifications.size());
    }

    private void clearNotifications() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to clear all notifications?",
                "Clear Notifications",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            notificationSystem.clearLog();
            refreshNotifications();
        }
    }
}
