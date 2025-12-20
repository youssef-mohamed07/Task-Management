package com.taskmanagement.view;

import javax.swing.*;
import java.awt.*;

/**
 * Side panel showing design patterns used in the application.
 */
public class SidePanel extends JPanel {

    private static final int PANEL_WIDTH = 260;
    private static final String[][] PATTERNS = {
        {"1", "Singleton", "TaskManager"},
        {"2", "Factory", "TaskFactory"},
        {"3", "Observer", "TaskObserver"},
        {"4", "Strategy", "Sort/Filter"},
        {"5", "Command", "Undo/Redo"},
        {"6", "Decorator", "Task Behaviors"},
        {"7", "MVC", "Architecture"}
    };

    public SidePanel() {
        initializePanel();
    }

    private void initializePanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(ColorScheme.SIDEBAR_BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(
            UIConstants.PADDING_XLARGE, UIConstants.PADDING_LARGE,
            UIConstants.PADDING_XLARGE, UIConstants.PADDING_LARGE
        ));
        setPreferredSize(new Dimension(PANEL_WIDTH, 0));

        addTitle();
        addPatternCards();
    }

    private void addTitle() {
        JLabel title = new JLabel("Design Patterns");
        title.setFont(UIConstants.FONT_BOLD_LARGE);
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(title);
        add(Box.createVerticalStrut(UIConstants.PADDING_LARGE));
    }

    private void addPatternCards() {
        for (String[] pattern : PATTERNS) {
            JPanel card = createPatternCard(pattern[0], pattern[1], pattern[2]);
            card.setAlignmentX(Component.LEFT_ALIGNMENT);
            add(card);
            add(Box.createVerticalStrut(UIConstants.PADDING_SMALL));
        }
    }

    private JPanel createPatternCard(String num, String name, String desc) {
        JPanel card = new JPanel(new BorderLayout(10, 0));
        card.setBackground(ColorScheme.PRIMARY_LIGHT);
        card.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        card.setMaximumSize(new Dimension(220, 55));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel nameLabel = new JLabel(num + ". " + name);
        nameLabel.setFont(UIConstants.FONT_BOLD);
        nameLabel.setForeground(Color.WHITE);

        JLabel descLabel = new JLabel(desc);
        descLabel.setFont(UIConstants.FONT_PLAIN_SMALL);
        descLabel.setForeground(new Color(200, 210, 220));

        textPanel.add(nameLabel);
        textPanel.add(descLabel);
        card.add(textPanel, BorderLayout.CENTER);

        return card;
    }
}
