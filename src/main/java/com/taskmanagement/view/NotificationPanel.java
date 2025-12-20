package com.taskmanagement.view;

import com.taskmanagement.service.NotificationSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Notification history panel.
 */
public class NotificationPanel extends BaseDialog {

    private JTable notificationTable;
    private DefaultTableModel tableModel;
    private final NotificationSystem notificationSystem;

    public NotificationPanel(Frame owner) {
        super(owner, "Notification History", 700, 520);
        this.notificationSystem = NotificationSystem.getInstance();
        initializeComponents();
        refreshNotifications();
    }

    private void initializeComponents() {
        setupTable();
        setupButtons();
    }

    private void setupTable() {
        String[] columns = {"#", "Time", "Message"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };

        notificationTable = new JTable(tableModel);
        notificationTable.setFont(UIConstants.FONT_PLAIN);
        notificationTable.setRowHeight(UIConstants.ROW_HEIGHT);
        notificationTable.setBackground(Color.WHITE);
        notificationTable.setShowGrid(false);
        notificationTable.setIntercellSpacing(new Dimension(0, 0));
        notificationTable.setSelectionBackground(ColorScheme.TABLE_SELECTED);

        notificationTable.setDefaultRenderer(Object.class, new NotificationCellRenderer());
        TableHelper.setupHeader(notificationTable);

        notificationTable.getColumnModel().getColumn(0).setMaxWidth(50);
        notificationTable.getColumnModel().getColumn(1).setPreferredWidth(140);
        notificationTable.getColumnModel().getColumn(1).setMaxWidth(160);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createEmptyBorder(
            UIConstants.PADDING_MEDIUM, UIConstants.PADDING_MEDIUM, 0, UIConstants.PADDING_MEDIUM
        ));
        tablePanel.add(createStyledScrollPane(notificationTable), BorderLayout.CENTER);

        contentPanel.add(tablePanel, BorderLayout.CENTER);
    }

    private void setupButtons() {
        ModernButton refreshBtn = new ModernButton("Refresh", ColorScheme.PRIMARY_LIGHT);
        ModernButton clearBtn = new ModernButton("Clear All", ColorScheme.DANGER);

        refreshBtn.addActionListener(e -> refreshNotifications());
        clearBtn.addActionListener(e -> clearNotifications());

        addButton(refreshBtn);
        addButton(clearBtn);
        addButton(createCloseButton());
    }

    private void refreshNotifications() {
        List<String> notifications = notificationSystem.getNotificationLog();
        tableModel.setRowCount(0);

        if (notifications.isEmpty()) {
            tableModel.addRow(new Object[]{"-", "-", "No notifications yet"});
            setCountText("0 notifications");
            return;
        }

        int index = 1;
        for (int i = notifications.size() - 1; i >= 0; i--) {
            String entry = notifications.get(i);
            String time = "";
            String message = entry;

            if (entry.startsWith("[") && entry.contains("]")) {
                int pos = entry.indexOf("]");
                time = entry.substring(1, pos);
                message = entry.substring(pos + 2);
            }
            tableModel.addRow(new Object[]{index++, time, message});
        }

        setCountText(notifications.size() + " notification" + (notifications.size() != 1 ? "s" : ""));
    }

    private void clearNotifications() {
        int confirm = JOptionPane.showConfirmDialog(this, "Clear all notifications?",
                "Confirm", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            notificationSystem.clearLog();
            refreshNotifications();
        }
    }

    private static class NotificationCellRenderer extends DefaultTableCellRenderer {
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

            if (column == 0) {
                cell.setHorizontalAlignment(SwingConstants.CENTER);
                cell.setForeground(ColorScheme.TEXT_MUTED);
            } else if (column == 1) {
                cell.setForeground(ColorScheme.TEXT_SECONDARY);
                cell.setFont(UIConstants.FONT_PLAIN_SMALL);
            }

            return cell;
        }
    }
}
