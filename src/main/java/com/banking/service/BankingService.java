package com.banking.service;

import com.banking.config.DatabaseConnection;
import com.banking.dao.CustomerDAO;
import com.banking.dao.TransactionDAO;
import com.banking.model.Customer;
import com.banking.model.Transaction;
import com.banking.util.ValidationUtil;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class BankingService implements BankingOperations {
    private final CustomerDAO customerDAO = new CustomerDAO();
    private final TransactionDAO transactionDAO = new TransactionDAO();

    @Override
    public void deposit(String accountNumber, BigDecimal amount) throws Exception {
        validateAmount(amount);
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try {
                Customer customer = customerDAO.findByAccountNumber(connection, accountNumber, true);
                if (customer == null) throw new BankingException("Account not found.");
                BigDecimal newBalance = customer.getBalance().add(amount).setScale(2);
                if (!customerDAO.updateBalance(connection, accountNumber, newBalance)) {
                    throw new BankingException("Deposit could not be completed.");
                }
                transactionDAO.insert(connection, accountNumber, "DEPOSIT", amount,
                        "Cash deposit to account");
                connection.commit();
            } catch (Exception exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        }
    }

    @Override
    public void withdraw(String accountNumber, BigDecimal amount) throws Exception {
        validateAmount(amount);
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try {
                Customer customer = customerDAO.findByAccountNumber(connection, accountNumber, true);
                if (customer == null) throw new BankingException("Account not found.");
                if (customer.getBalance().compareTo(amount) < 0) {
                    throw new BankingException("Insufficient balance.");
                }
                BigDecimal newBalance = customer.getBalance().subtract(amount).setScale(2);
                if (!customerDAO.updateBalance(connection, accountNumber, newBalance)) {
                    throw new BankingException("Withdrawal could not be completed.");
                }
                transactionDAO.insert(connection, accountNumber, "WITHDRAWAL", amount,
                        "Cash withdrawal from account");
                connection.commit();
            } catch (Exception exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        }
    }

    @Override
    public void transfer(String senderAccount, String receiverAccount, BigDecimal amount) throws Exception {
        validateAmount(amount);
        if (ValidationUtil.isBlank(receiverAccount)) {
            throw new BankingException("Receiver account number is required.");
        }
        if (senderAccount.equals(receiverAccount.trim())) {
            throw new BankingException("Cannot transfer money to the same account.");
        }

        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try {
                Customer sender = customerDAO.findByAccountNumber(connection, senderAccount, true);
                Customer receiver = customerDAO.findByAccountNumber(connection, receiverAccount.trim(), true);
                if (sender == null) throw new BankingException("Sender account not found.");
                if (receiver == null) throw new BankingException("Receiver account not found.");
                if (sender.getBalance().compareTo(amount) < 0) {
                    throw new BankingException("Insufficient balance.");
                }

                BigDecimal senderBalance = sender.getBalance().subtract(amount).setScale(2);
                BigDecimal receiverBalance = receiver.getBalance().add(amount).setScale(2);
                if (!customerDAO.updateBalance(connection, senderAccount, senderBalance)
                        || !customerDAO.updateBalance(connection, receiverAccount.trim(), receiverBalance)) {
                    throw new BankingException("Transfer could not be completed.");
                }

                transactionDAO.insert(connection, senderAccount, "TRANSFER_SENT", amount,
                        "Transfer sent to " + receiverAccount.trim());
                transactionDAO.insert(connection, receiverAccount.trim(), "TRANSFER_RECEIVED", amount,
                        "Transfer received from " + senderAccount);
                connection.commit();
            } catch (Exception exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        } catch (SQLException exception) {
            throw new BankingException("Database transfer error: " + exception.getMessage(), exception);
        }
    }

    @Override
    public Customer getAccount(String accountNumber) throws Exception {
        Customer customer = customerDAO.findByAccountNumber(accountNumber);
        if (customer == null) throw new BankingException("Account not found.");
        return customer;
    }

    @Override
    public List<Transaction> getTransactions(String accountNumber) throws Exception {
        return transactionDAO.findByAccountNumber(accountNumber);
    }

    private void validateAmount(BigDecimal amount) throws BankingException {
        if (!ValidationUtil.isPositiveAmount(amount)) {
            throw new BankingException("Enter a valid positive amount with at most two decimal places.");
        }
    }
}
