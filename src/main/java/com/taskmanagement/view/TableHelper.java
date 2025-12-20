package com.taskmanagement.view;

import javax.swing.*;
import java.awt.*;

/**
 * Helper class for common table styling operations.
 */
public final class TableHelper {

    private TableHelper() {}

    public static void setupHeader(JTable table) {
        table.getTableHeader().setDefaultRenderer((t, value, isSelected, hasFocus, row, column) -> {
            JLabel label = new JLabel(value != null ? value.toString() : "");
            label.setFont(UIConstants.FONT_BOLD);
            label.setForeground(Color.WHITE);
            label.setBackground(ColorScheme.TABLE_HEADER);
            label.setOpaque(true);
            label.setBorder(UIConstants.createCellPadding());
            return label;
        });
        table.getTableHeader().setPreferredSize(new Dimension(0, UIConstants.ROW_HEIGHT_LARGE));
        table.getTableHeader().setReorderingAllowed(false);
    }
}
