package com.banking.ui;

import com.banking.model.Customer;
import com.banking.service.BankingService;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.GridLayout;
import java.math.BigDecimal;

public class DepositFrame extends JDialog {
    public DepositFrame(Customer customer, BankingService service, DashboardFrame dashboard) {
        setTitle("Deposit Money");
        setModal(true);
        setSize(420, 220);
        setLocationRelativeTo(dashboard);

        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        panel.setBackground(UiTheme.BACKGROUND);
        JLabel label = new JLabel("Enter deposit amount:");
        label.setFont(UiTheme.LABEL_FONT);
        JTextField amountField = new JTextField();
        UiTheme.styleField(amountField);
        JButton depositButton = new JButton("Deposit");
        UiTheme.styleButton(depositButton);

        depositButton.addActionListener(event -> {
            try {
                BigDecimal amount = new BigDecimal(amountField.getText().trim());
                service.deposit(customer.getAccountNumber(), amount);
                dashboard.refresh();
                JOptionPane.showMessageDialog(this, "Deposit completed successfully.",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } catch (NumberFormatException exception) {
                JOptionPane.showMessageDialog(this, "Enter a valid numeric amount.",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception exception) {
                JOptionPane.showMessageDialog(this, exception.getMessage(),
                        "Deposit Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        panel.add(label);
        panel.add(amountField);
        panel.add(depositButton);
        add(panel);
    }
}
