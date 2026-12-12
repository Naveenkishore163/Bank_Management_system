package com.banking.ui;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.Font;

public final class UiTheme {
    public static final Color PRIMARY = new Color(32, 96, 145);
    public static final Color PRIMARY_DARK = new Color(21, 70, 112);
    public static final Color BACKGROUND = new Color(245, 248, 251);
    public static final Color TEXT = new Color(35, 45, 55);
    public static final Color WHITE = Color.WHITE;
    public static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font LABEL_FONT = new Font("Segoe UI", Font.PLAIN, 14);

    private UiTheme() {
    }

    public static void styleButton(JButton button) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(WHITE);
        button.setBackground(PRIMARY);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
    }

    public static void styleField(JTextField field) {
        field.setFont(LABEL_FONT);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(195, 205, 214)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
    }
}
