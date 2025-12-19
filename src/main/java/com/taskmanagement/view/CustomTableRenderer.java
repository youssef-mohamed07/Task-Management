package com.taskmanagement.view;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

/**
 * Modern custom cell renderer with color coding.
 */
public class CustomTableRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus,
            int row, int column) {

        JLabel cell = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        cell.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cell.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        if (!isSelected) {
            cell.setBackground(row % 2 == 0 ? Color.WHITE : ColorScheme.TABLE_ALT_ROW);
            cell.setForeground(ColorScheme.TEXT_PRIMARY);
        } else {
            cell.setBackground(ColorScheme.TABLE_SELECTED);
            cell.setForeground(ColorScheme.TEXT_PRIMARY);
        }

        if (value != null && !isSelected) {
            String columnName = table.getColumnName(column);

            switch (columnName) {
                case "Priority":
                    stylePriorityCell(cell, value.toString());
                    break;
                case "Status":
                    styleStatusCell(cell, value.toString());
                    break;
                case "Type":
                    styleTypeCell(cell, value.toString(), row);
                    break;
            }
        }

        return cell;
    }

    private void stylePriorityCell(JLabel cell, String priority) {
        cell.setFont(new Font("Segoe UI", Font.BOLD, 12));
        cell.setHorizontalAlignment(SwingConstants.CENTER);

        switch (priority) {
            case "Urgent":
                cell.setBackground(ColorScheme.DANGER_LIGHT);
                cell.setForeground(ColorScheme.PRIORITY_URGENT);
                break;
            case "High":
                cell.setBackground(new Color(255, 240, 230));
                cell.setForeground(ColorScheme.PRIORITY_HIGH);
                break;
            case "Medium":
                cell.setBackground(ColorScheme.WARNING_LIGHT);
                cell.setForeground(ColorScheme.PRIORITY_MEDIUM);
                break;
            case "Low":
                cell.setBackground(ColorScheme.SUCCESS_LIGHT);
                cell.setForeground(ColorScheme.PRIORITY_LOW);
                break;
        }
    }

    private void styleStatusCell(JLabel cell, String status) {
        cell.setFont(new Font("Segoe UI", Font.BOLD, 12));
        cell.setHorizontalAlignment(SwingConstants.CENTER);

        switch (status) {
            case "Completed":
                cell.setBackground(ColorScheme.SUCCESS_LIGHT);
                cell.setForeground(ColorScheme.STATUS_COMPLETED);
                break;
            case "In Progress":
                cell.setBackground(ColorScheme.INFO_LIGHT);
                cell.setForeground(ColorScheme.STATUS_IN_PROGRESS);
                break;
            case "To Do":
                cell.setBackground(new Color(240, 242, 245));
                cell.setForeground(ColorScheme.STATUS_TODO);
                break;
            case "Cancelled":
                cell.setBackground(new Color(240, 242, 245));
                cell.setForeground(ColorScheme.STATUS_CANCELLED);
                break;
        }
    }

    private void styleTypeCell(JLabel cell, String type, int row) {
        cell.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        if ("Urgent".equals(type)) {
            cell.setForeground(ColorScheme.DANGER);
            cell.setFont(new Font("Segoe UI", Font.BOLD, 12));
        } else if ("Bug".equals(type)) {
            cell.setForeground(ColorScheme.DANGER);
        } else if ("Feature".equals(type)) {
            cell.setForeground(ColorScheme.ACCENT);
        } else {
            cell.setForeground(ColorScheme.TEXT_PRIMARY);
        }
    }
}
