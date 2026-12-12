package com.banking.ui;

import com.banking.model.Customer;
import com.banking.service.AuthenticationService;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

public class LoginFrame extends JFrame {
    private final JTextField accountField = new JTextField(18);
    private final JPasswordField passwordField = new JPasswordField(18);
    private final AuthenticationService authenticationService = new AuthenticationService();

    public LoginFrame() {
        setTitle("Banking System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 420);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(UiTheme.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("Secure Bank Login", SwingConstants.CENTER);
        title.setFont(UiTheme.TITLE_FONT);
        title.setForeground(UiTheme.PRIMARY_DARK);

        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Create Account");
        UiTheme.styleButton(loginButton);
        UiTheme.styleButton(registerButton);
        registerButton.setBackground(new Color(92, 145, 118));
        UiTheme.styleField(accountField);
        UiTheme.styleField(passwordField);

        loginButton.addActionListener(event -> login());
        registerButton.addActionListener(event -> {
            dispose();
            new RegisterFrame().setVisible(true);
        });

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.insets = new Insets(8, 0, 8, 0);
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.weightx = 1;
        card.add(title, constraints);
        card.add(createLabel("Account Number"), constraints);
        card.add(accountField, constraints);
        card.add(createLabel("Password"), constraints);
        card.add(passwordField, constraints);
        card.add(loginButton, constraints);
        card.add(registerButton, constraints);

        JPanel background = new JPanel(new BorderLayout());
        background.setBackground(UiTheme.BACKGROUND);
        background.setBorder(BorderFactory.createEmptyBorder(35, 40, 35, 40));
        background.add(card, BorderLayout.CENTER);
        setContentPane(background);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(UiTheme.LABEL_FONT);
        label.setForeground(UiTheme.TEXT);
        return label;
    }

    private void login() {
        try {
            Customer customer = authenticationService.login(accountField.getText(),
                    new String(passwordField.getPassword()));
            dispose();
            new DashboardFrame(customer).setVisible(true);
        } catch (Exception exception) {
            JOptionPane.showMessageDialog(this, exception.getMessage(), "Login Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
