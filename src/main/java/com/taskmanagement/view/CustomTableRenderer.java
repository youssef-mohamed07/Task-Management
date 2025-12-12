package com.taskmanagement.view;

import com.taskmanagement.model.TaskPriority;
import com.taskmanagement.model.TaskStatus;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

/**
 * Custom cell renderer for the task table with color coding.
 */
public class CustomTableRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus,
            int row, int column) {
        Component cell = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        // Set font
        cell.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        // Default colors
        if (!isSelected) {
            cell.setBackground(row % 2 == 0 ? Color.WHITE : ColorScheme.TABLE_ALT_ROW);
            cell.setForeground(ColorScheme.TEXT_PRIMARY);
        } else {
            cell.setBackground(ColorScheme.TABLE_SELECTED);
            cell.setForeground(ColorScheme.TEXT_PRIMARY);
        }

        // Color coding based on column
        if (value != null && !isSelected) {
            String columnName = table.getColumnName(column);

            switch (columnName) {
                case "Priority":
                    applyPriorityColor(cell, value.toString());
                    break;
                case "Status":
                    applyStatusColor(cell, value.toString());
                    break;
                case "Type":
                    applyTypeStyle(cell, value.toString());
                    break;
            }
        }

        // Add padding
        setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        return cell;
    }

    private void applyPriorityColor(Component cell, String priority) {
        Color bgColor = switch (priority) {
            case "Urgent" -> new Color(255, 240, 245);
            case "High" -> new Color(255, 247, 230);
            case "Medium" -> new Color(255, 253, 231);
            case "Low" -> new Color(232, 245, 253);
            default -> cell.getBackground();
        };

        Color fgColor = switch (priority) {
            case "Urgent" -> ColorScheme.PRIORITY_URGENT;
            case "High" -> ColorScheme.PRIORITY_HIGH;
            case "Medium" -> ColorScheme.PRIORITY_MEDIUM;
            case "Low" -> ColorScheme.PRIORITY_LOW;
            default -> cell.getForeground();
        };

        cell.setBackground(bgColor);
        cell.setForeground(fgColor);
        cell.setFont(cell.getFont().deriveFont(Font.BOLD));
    }

    private void applyStatusColor(Component cell, String status) {
        Color bgColor = switch (status) {
            case "Completed" -> new Color(232, 248, 245);
            case "In Progress" -> new Color(232, 245, 253);
            case "To Do" -> new Color(245, 245, 245);
            case "Cancelled" -> new Color(250, 250, 250);
            default -> cell.getBackground();
        };

        Color fgColor = switch (status) {
            case "Completed" -> ColorScheme.STATUS_COMPLETED;
            case "In Progress" -> ColorScheme.STATUS_IN_PROGRESS;
            case "To Do" -> ColorScheme.STATUS_TODO;
            case "Cancelled" -> ColorScheme.STATUS_CANCELLED;
            default -> cell.getForeground();
        };

        cell.setBackground(bgColor);
        cell.setForeground(fgColor);
        cell.setFont(cell.getFont().deriveFont(Font.BOLD));
    }

    private void applyTypeStyle(Component cell, String type) {
        if ("Urgent".equals(type)) {
            cell.setForeground(ColorScheme.PRIORITY_URGENT);
            cell.setFont(cell.getFont().deriveFont(Font.BOLD));
        } else if ("Recurring".equals(type)) {
            cell.setForeground(ColorScheme.ACCENT);
            cell.setFont(cell.getFont().deriveFont(Font.ITALIC));
        }
    }
}
