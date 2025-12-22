package com.taskmanagement.view;

import javax.swing.*;
import java.awt.*;

/**
 * Helper class for common table styling operations.
 */
public final class TableHelper {

    private TableHelper() {}

    /**
     * Configures the table header with custom styling.
     */
    public static void setupHeader(JTable table) {
        table.getTableHeader().setDefaultRenderer((t, value, isSelected, hasFocus, row, column) -> {
            JLabel label = new JLabel(value != null ? value.toString() : "");
            label.setFont(UIConstants.FONT_BOLD);
            label.setForeground(Color.WHITE);
            label.setBackground(ColorScheme.TABLE_HEADER);
            label.setOpaque(true);
            label.setBorder(UIConstants.createCellPadding());
            
            // Align header with cell content
            String columnName = value != null ? value.toString() : "";
            switch (columnName) {
                case "Priority", "Status" -> label.setHorizontalAlignment(SwingConstants.CENTER);
                default -> label.setHorizontalAlignment(SwingConstants.LEFT);
            }
            
            return label;
        });
        table.getTableHeader().setPreferredSize(new Dimension(0, UIConstants.ROW_HEIGHT_LARGE));
        table.getTableHeader().setReorderingAllowed(false);
    }
}
