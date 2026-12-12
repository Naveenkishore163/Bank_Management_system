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

public class TransferFrame extends JDialog {
    public TransferFrame(Customer customer, BankingService service, DashboardFrame dashboard) {
        setTitle("Transfer Money");
        setModal(true);
        setSize(460, 300);
        setLocationRelativeTo(dashboard);

        JPanel panel = new JPanel(new GridLayout(5, 1, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        panel.setBackground(UiTheme.BACKGROUND);

        JLabel receiverLabel = new JLabel("Receiver Account Number:");
        JTextField receiverField = new JTextField();
        JLabel amountLabel = new JLabel("Transfer Amount:");
        JTextField amountField = new JTextField();
        JButton transferButton = new JButton("Transfer Money");
        UiTheme.styleField(receiverField);
        UiTheme.styleField(amountField);
        UiTheme.styleButton(transferButton);

        transferButton.addActionListener(event -> {
            try {
                BigDecimal amount = new BigDecimal(amountField.getText().trim());
                service.transfer(customer.getAccountNumber(), receiverField.getText(), amount);
                dashboard.refresh();
                JOptionPane.showMessageDialog(this, "Transfer completed successfully.",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } catch (NumberFormatException exception) {
                JOptionPane.showMessageDialog(this, "Enter a valid numeric amount.",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception exception) {
                JOptionPane.showMessageDialog(this, exception.getMessage(),
                        "Transfer Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        panel.add(receiverLabel);
        panel.add(receiverField);
        panel.add(amountLabel);
        panel.add(amountField);
        panel.add(transferButton);
        add(panel);
    }
}
