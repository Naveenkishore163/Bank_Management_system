package com.banking.ui;

import com.banking.model.Customer;
import com.banking.service.BankingService;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class DashboardFrame extends JFrame {
    private final Customer customer;
    private final BankingService bankingService = new BankingService();
    private final JLabel nameLabel = new JLabel();
    private final JLabel accountLabel = new JLabel();
    private final JLabel balanceLabel = new JLabel();

    public DashboardFrame(Customer customer) {
        this.customer = customer;
        setTitle("Banking Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 500);
        setLocationRelativeTo(null);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UiTheme.PRIMARY_DARK);
        header.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        nameLabel.setFont(UiTheme.TITLE_FONT);
        nameLabel.setForeground(UiTheme.WHITE);
        accountLabel.setFont(UiTheme.LABEL_FONT);
        accountLabel.setForeground(UiTheme.WHITE);

        JPanel identity = new JPanel(new GridLayout(2, 1));
        identity.setOpaque(false);
        identity.add(nameLabel);
        identity.add(accountLabel);
        header.add(identity, BorderLayout.WEST);

        JPanel content = new JPanel(new BorderLayout(20, 20));
        content.setBackground(UiTheme.BACKGROUND);
        content.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JPanel balanceCard = new JPanel();
        balanceCard.setBackground(UiTheme.WHITE);
        balanceCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new java.awt.Color(220, 226, 232)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        JLabel balanceTitle = new JLabel("Available Balance");
        balanceTitle.setFont(UiTheme.LABEL_FONT);
        balanceTitle.setForeground(UiTheme.TEXT);
        balanceLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 30));
        balanceLabel.setForeground(UiTheme.PRIMARY_DARK);
        balanceCard.add(balanceTitle);
        balanceCard.add(balanceLabel);

        JPanel actions = new JPanel(new GridLayout(2, 2, 15, 15));
        actions.setOpaque(false);
        JButton deposit = createActionButton("Deposit Money", new java.awt.Color(46, 125, 83));
        JButton withdraw = createActionButton("Withdraw Money", new java.awt.Color(192, 130, 38));
        JButton transfer = createActionButton("Transfer Money", UiTheme.PRIMARY);
        JButton history = createActionButton("Transaction History", new java.awt.Color(100, 112, 125));

        deposit.addActionListener(event -> new DepositFrame(customer, bankingService, this).setVisible(true));
        withdraw.addActionListener(event -> new WithdrawFrame(customer, bankingService, this).setVisible(true));
        transfer.addActionListener(event -> new TransferFrame(customer, bankingService, this).setVisible(true));
        history.addActionListener(event -> new TransactionHistoryFrame(customer, bankingService).setVisible(true));
        actions.add(deposit);
        actions.add(withdraw);
        actions.add(transfer);
        actions.add(history);

        JButton logout = new JButton("Logout");
        UiTheme.styleButton(logout);
        logout.setBackground(new java.awt.Color(170, 67, 67));
        logout.addActionListener(event -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        content.add(balanceCard, BorderLayout.NORTH);
        content.add(actions, BorderLayout.CENTER);
        content.add(logout, BorderLayout.SOUTH);

        setLayout(new BorderLayout());
        add(header, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
        refresh();
    }

    private JButton createActionButton(String text, java.awt.Color color) {
        JButton button = new JButton(text);
        UiTheme.styleButton(button);
        button.setBackground(color);
        return button;
    }

    public void refresh() {
        try {
            Customer updated = bankingService.getAccount(customer.getAccountNumber());
            customer.setBalance(updated.getBalance());
            nameLabel.setText("Welcome, " + customer.getFullName());
            accountLabel.setText("Account: " + customer.getAccountNumber());
            balanceLabel.setText("$ " + customer.getBalance().toPlainString());
        } catch (Exception exception) {
            nameLabel.setText("Welcome, " + customer.getFullName());
            accountLabel.setText("Account: " + customer.getAccountNumber());
            balanceLabel.setText("Unavailable");
        }
    }
}
