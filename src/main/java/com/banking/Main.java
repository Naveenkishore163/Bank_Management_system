package com.banking;

import com.banking.ui.LoginFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Application entry point for the Banking Management System.
 * UI and database components will be added in later development steps.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Continue with the platform's default fallback look and feel.
            }
            new LoginFrame().setVisible(true);
        });
    }
}
