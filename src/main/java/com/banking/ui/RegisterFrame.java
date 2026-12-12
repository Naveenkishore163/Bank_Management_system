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
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

public class RegisterFrame extends JFrame {
    private final JTextField nameField = new JTextField(20);
    private final JTextField emailField = new JTextField(20);
    private final JTextField phoneField = new JTextField(20);
    private final JTextField addressField = new JTextField(20);
    private final JPasswordField passwordField = new JPasswordField(20);
    private final AuthenticationService authenticationService = new AuthenticationService();

    public RegisterFrame() {
        setTitle("Create Bank Account");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 560);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(UiTheme.BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));

        JLabel title = new JLabel("New Customer Registration");
        title.setFont(UiTheme.TITLE_FONT);
        title.setForeground(UiTheme.PRIMARY_DARK);

        JButton registerButton = new JButton("Create Account");
        JButton backButton = new JButton("Back to Login");
        UiTheme.styleButton(registerButton);
        UiTheme.styleButton(backButton);
        backButton.setBackground(new Color(100, 112, 125));

        JTextField[] fields = {nameField, emailField, phoneField, addressField};
        JPasswordField[] passwords = {passwordField};
        for (JTextField field : fields) UiTheme.styleField(field);
        for (JPasswordField field : passwords) UiTheme.styleField(field);

        registerButton.addActionListener(event -> register());
        backButton.addActionListener(event -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        c.insets = new Insets(7, 0, 7, 0);
        panel.add(title, c);
        addField(panel, c, "Full Name", nameField);
        addField(panel, c, "Email Address", emailField);
        addField(panel, c, "Phone Number", phoneField);
        addField(panel, c, "Address", addressField);
        addField(panel, c, "Password", passwordField);
        panel.add(registerButton, c);
        panel.add(backButton, c);

        add(panel);
    }

    private void addField(JPanel panel, GridBagConstraints c, String labelText,
                          javax.swing.text.JTextComponent field) {
        JLabel label = new JLabel(labelText);
        label.setFont(UiTheme.LABEL_FONT);
        panel.add(label, c);
        panel.add(field, c);
    }

    private void register() {
        try {
            Customer customer = authenticationService.register(
                    nameField.getText(), emailField.getText(), phoneField.getText(),
                    addressField.getText(), new String(passwordField.getPassword()));
            JOptionPane.showMessageDialog(this,
                    "Account created successfully!\nYour account number: "
                            + customer.getAccountNumber(),
                    "Registration Successful", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            new LoginFrame().setVisible(true);
        } catch (Exception exception) {
            JOptionPane.showMessageDialog(this, exception.getMessage(), "Registration Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
