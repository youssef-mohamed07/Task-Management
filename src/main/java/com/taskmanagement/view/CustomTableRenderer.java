package com.taskmanagement.view;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

/**
 * Custom cell renderer with color coding for priority and status.
 */
public class CustomTableRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {

        JLabel cell = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        cell.setFont(UIConstants.FONT_PLAIN);
        cell.setBorder(BorderFactory.createEmptyBorder(
            UIConstants.PADDING_SMALL, UIConstants.PADDING_NORMAL,
            UIConstants.PADDING_SMALL, UIConstants.PADDING_NORMAL
        ));
        
        // Default alignment - left
        cell.setHorizontalAlignment(SwingConstants.LEFT);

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
                case "Priority" -> stylePriorityCell(cell, value.toString());
                case "Status" -> styleStatusCell(cell, value.toString());
                case "Type" -> styleTypeCell(cell, value.toString());
            }
        }

        return cell;
    }

    private void stylePriorityCell(JLabel cell, String priority) {
        cell.setFont(UIConstants.FONT_BOLD_SMALL);
        cell.setHorizontalAlignment(SwingConstants.CENTER);

        switch (priority) {
            case "Urgent" -> { cell.setBackground(ColorScheme.DANGER_LIGHT); cell.setForeground(ColorScheme.PRIORITY_URGENT); }
            case "High" -> { cell.setBackground(new Color(255, 240, 230)); cell.setForeground(ColorScheme.PRIORITY_HIGH); }
            case "Medium" -> { cell.setBackground(ColorScheme.WARNING_LIGHT); cell.setForeground(ColorScheme.PRIORITY_MEDIUM); }
            case "Low" -> { cell.setBackground(ColorScheme.SUCCESS_LIGHT); cell.setForeground(ColorScheme.PRIORITY_LOW); }
        }
    }

    private void styleStatusCell(JLabel cell, String status) {
        cell.setFont(UIConstants.FONT_BOLD_SMALL);
        cell.setHorizontalAlignment(SwingConstants.CENTER);

        switch (status) {
            case "Completed" -> { cell.setBackground(ColorScheme.SUCCESS_LIGHT); cell.setForeground(ColorScheme.STATUS_COMPLETED); }
            case "In Progress" -> { cell.setBackground(ColorScheme.INFO_LIGHT); cell.setForeground(ColorScheme.STATUS_IN_PROGRESS); }
            case "To Do" -> { cell.setBackground(new Color(240, 242, 245)); cell.setForeground(ColorScheme.STATUS_TODO); }
            case "Cancelled" -> { cell.setBackground(new Color(240, 242, 245)); cell.setForeground(ColorScheme.STATUS_CANCELLED); }
        }
    }

    private void styleTypeCell(JLabel cell, String type) {
        cell.setFont(UIConstants.FONT_PLAIN_SMALL);

        switch (type) {
            case "Urgent" -> { cell.setForeground(ColorScheme.DANGER); cell.setFont(UIConstants.FONT_BOLD_SMALL); }
            case "Bug" -> cell.setForeground(ColorScheme.DANGER);
            case "Feature" -> cell.setForeground(ColorScheme.ACCENT);
            default -> cell.setForeground(ColorScheme.TEXT_PRIMARY);
        }
    }
}
