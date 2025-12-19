package com.taskmanagement.view;

import java.awt.Color;

/**
 * Navy color scheme for the application.
 * Based on: #1B3C53, #234C6A, #456882, #E3E3E3
 */
public class ColorScheme {
    // Primary colors - Navy palette
    public static final Color PRIMARY = new Color(27, 60, 83);         // #1B3C53
    public static final Color PRIMARY_DARK = new Color(18, 45, 65);    // Darker
    public static final Color PRIMARY_LIGHT = new Color(35, 76, 106);  // #234C6A
    public static final Color PRIMARY_MEDIUM = new Color(69, 104, 130); // #456882
    public static final Color PRIMARY_SUBTLE = new Color(227, 227, 227); // #E3E3E3

    // Accent colors
    public static final Color ACCENT = new Color(69, 104, 130);        // #456882
    public static final Color SUCCESS = new Color(46, 125, 100);       // Teal green
    public static final Color SUCCESS_LIGHT = new Color(220, 240, 235);
    public static final Color WARNING = new Color(200, 150, 50);       // Muted gold
    public static final Color WARNING_LIGHT = new Color(250, 245, 225);
    public static final Color DANGER = new Color(180, 70, 70);         // Muted red
    public static final Color DANGER_LIGHT = new Color(250, 230, 230);
    public static final Color INFO = new Color(35, 76, 106);           // #234C6A
    public static final Color INFO_LIGHT = new Color(225, 235, 245);

    // Priority colors
    public static final Color PRIORITY_LOW = new Color(46, 125, 100);
    public static final Color PRIORITY_MEDIUM = new Color(200, 150, 50);
    public static final Color PRIORITY_HIGH = new Color(200, 120, 60);
    public static final Color PRIORITY_URGENT = new Color(180, 70, 70);

    // Status colors
    public static final Color STATUS_TODO = new Color(120, 130, 140);
    public static final Color STATUS_IN_PROGRESS = new Color(35, 76, 106);
    public static final Color STATUS_COMPLETED = new Color(46, 125, 100);
    public static final Color STATUS_CANCELLED = new Color(150, 155, 160);

    // Background colors
    public static final Color BACKGROUND = new Color(240, 242, 245);
    public static final Color BACKGROUND_DARK = new Color(227, 227, 227); // #E3E3E3
    public static final Color CARD_BACKGROUND = Color.WHITE;
    public static final Color SIDEBAR_BACKGROUND = new Color(27, 60, 83);  // #1B3C53
    public static final Color TOOLBAR_BACKGROUND = new Color(35, 76, 106); // #234C6A

    // Text colors
    public static final Color TEXT_PRIMARY = new Color(27, 60, 83);
    public static final Color TEXT_SECONDARY = new Color(90, 100, 110);
    public static final Color TEXT_MUTED = new Color(140, 150, 160);
    public static final Color TEXT_LIGHT = Color.WHITE;

    // Border colors
    public static final Color BORDER = new Color(200, 205, 210);
    public static final Color BORDER_LIGHT = new Color(220, 225, 230);
    public static final Color BORDER_FOCUS = new Color(35, 76, 106);

    // Table colors
    public static final Color TABLE_HEADER = new Color(27, 60, 83);    // #1B3C53
    public static final Color TABLE_SELECTED = new Color(210, 225, 240);
    public static final Color TABLE_HOVER = new Color(240, 242, 245);
    public static final Color TABLE_ALT_ROW = new Color(248, 249, 250);

    // Gradient colors
    public static final Color GRADIENT_START = new Color(27, 60, 83);  // #1B3C53
    public static final Color GRADIENT_END = new Color(69, 104, 130);  // #456882

    // Shadow color
    public static final Color SHADOW = new Color(0, 0, 0, 20);
}
