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

public class WithdrawFrame extends JDialog {
    public WithdrawFrame(Customer customer, BankingService service, DashboardFrame dashboard) {
        setTitle("Withdraw Money");
        setModal(true);
        setSize(420, 220);
        setLocationRelativeTo(dashboard);

        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        panel.setBackground(UiTheme.BACKGROUND);
        JLabel label = new JLabel("Enter withdrawal amount:");
        label.setFont(UiTheme.LABEL_FONT);
        JTextField amountField = new JTextField();
        UiTheme.styleField(amountField);
        JButton withdrawButton = new JButton("Withdraw");
        UiTheme.styleButton(withdrawButton);

        withdrawButton.addActionListener(event -> {
            try {
                BigDecimal amount = new BigDecimal(amountField.getText().trim());
                service.withdraw(customer.getAccountNumber(), amount);
                dashboard.refresh();
                JOptionPane.showMessageDialog(this, "Withdrawal completed successfully.",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } catch (NumberFormatException exception) {
                JOptionPane.showMessageDialog(this, "Enter a valid numeric amount.",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception exception) {
                JOptionPane.showMessageDialog(this, exception.getMessage(),
                        "Withdrawal Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        panel.add(label);
        panel.add(amountField);
        panel.add(withdrawButton);
        add(panel);
    }
}
