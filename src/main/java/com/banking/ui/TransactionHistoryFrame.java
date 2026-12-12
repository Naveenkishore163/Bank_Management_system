package com.banking.ui;

import com.banking.model.Customer;
import com.banking.model.Transaction;
import com.banking.service.BankingService;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TransactionHistoryFrame extends JFrame {
    public TransactionHistoryFrame(Customer customer, BankingService service) {
        setTitle("Transaction History - " + customer.getAccountNumber());
        setSize(850, 500);
        setLocationRelativeTo(null);

        String[] columns = {"Transaction ID", "Type", "Amount", "Date & Time", "Description"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        try {
            List<Transaction> transactions = service.getTransactions(customer.getAccountNumber());
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            for (Transaction transaction : transactions) {
                model.addRow(new Object[]{
                        transaction.getTransactionId(),
                        transaction.getTransactionType(),
                        transaction.getAmount().toPlainString(),
                        transaction.getTransactionDate() == null
                                ? "" : transaction.getTransactionDate().format(formatter),
                        transaction.getDescription()
                });
            }
        } catch (Exception exception) {
            JOptionPane.showMessageDialog(this, exception.getMessage(), "History Error",
                    JOptionPane.ERROR_MESSAGE);
        }

        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.getTableHeader().setFont(UiTheme.LABEL_FONT);
        table.setFont(UiTheme.LABEL_FONT);

        JButton closeButton = new JButton("Close");
        UiTheme.styleButton(closeButton);
        closeButton.addActionListener(event -> dispose());

        JPanelWithPadding panel = new JPanelWithPadding(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(UiTheme.BACKGROUND);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(closeButton, BorderLayout.SOUTH);
        add(panel);
    }

    private static class JPanelWithPadding extends javax.swing.JPanel {
        private JPanelWithPadding(java.awt.LayoutManager layoutManager) {
            super(layoutManager);
        }
    }
}
