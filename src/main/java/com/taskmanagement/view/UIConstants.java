package com.taskmanagement.view;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

/**
 * Centralized UI constants for consistent styling across the application.
 */
public final class UIConstants {

    private UIConstants() {}

    // Font families
    public static final String FONT_FAMILY = "Segoe UI";

    // Font sizes
    public static final int FONT_SIZE_SMALL = 11;
    public static final int FONT_SIZE_NORMAL = 13;
    public static final int FONT_SIZE_MEDIUM = 14;
    public static final int FONT_SIZE_LARGE = 18;
    public static final int FONT_SIZE_TITLE = 22;

    // Common fonts
    public static final Font FONT_PLAIN_SMALL = new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_SMALL);
    public static final Font FONT_PLAIN = new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_NORMAL);
    public static final Font FONT_PLAIN_MEDIUM = new Font(FONT_FAMILY, Font.PLAIN, FONT_SIZE_MEDIUM);
    public static final Font FONT_BOLD = new Font(FONT_FAMILY, Font.BOLD, FONT_SIZE_NORMAL);
    public static final Font FONT_BOLD_SMALL = new Font(FONT_FAMILY, Font.BOLD, 12);
    public static final Font FONT_BOLD_MEDIUM = new Font(FONT_FAMILY, Font.BOLD, FONT_SIZE_MEDIUM);
    public static final Font FONT_BOLD_LARGE = new Font(FONT_FAMILY, Font.BOLD, FONT_SIZE_LARGE);
    public static final Font FONT_TITLE = new Font(FONT_FAMILY, Font.BOLD, FONT_SIZE_TITLE);

    // Spacing
    public static final int PADDING_SMALL = 8;
    public static final int PADDING_NORMAL = 12;
    public static final int PADDING_MEDIUM = 16;
    public static final int PADDING_LARGE = 20;
    public static final int PADDING_XLARGE = 24;
    public static final int PADDING_HEADER = 28;

    // Component sizes
    public static final int ROW_HEIGHT = 45;
    public static final int ROW_HEIGHT_LARGE = 48;
    public static final int HEADER_HEIGHT = 48;
    public static final int BUTTON_HEIGHT = 36;
    public static final int COMBO_WIDTH = 160;
    public static final int CORNER_RADIUS = 12;

    // Common borders
    public static Border createFieldBorder() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ColorScheme.BORDER, 1),
            BorderFactory.createEmptyBorder(PADDING_NORMAL, PADDING_MEDIUM, PADDING_NORMAL, PADDING_MEDIUM)
        );
    }

    public static Border createPanelPadding() {
        return BorderFactory.createEmptyBorder(PADDING_MEDIUM, PADDING_LARGE, PADDING_MEDIUM, PADDING_LARGE);
    }

    public static Border createHeaderPadding() {
        return BorderFactory.createEmptyBorder(PADDING_XLARGE, PADDING_HEADER, PADDING_XLARGE, PADDING_HEADER);
    }

    public static Border createCellPadding() {
        return BorderFactory.createEmptyBorder(10, 14, 10, 14);
    }
}
