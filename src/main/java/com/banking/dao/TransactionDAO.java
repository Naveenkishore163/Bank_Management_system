package com.banking.dao;

import com.banking.config.DatabaseConnection;
import com.banking.model.Transaction;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {
    public void insert(Connection connection, String accountNumber, String type,
                       BigDecimal amount, String description) throws SQLException {
        String sql = "INSERT INTO transactions "
                + "(account_number, transaction_type, amount, description) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, accountNumber);
            statement.setString(2, type);
            statement.setBigDecimal(3, amount);
            statement.setString(4, description);
            statement.executeUpdate();
        }
    }

    public List<Transaction> findByAccountNumber(String accountNumber) throws SQLException {
        String sql = "SELECT * FROM transactions WHERE account_number = ? "
                + "ORDER BY transaction_date DESC, transaction_id DESC";
        List<Transaction> transactions = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, accountNumber);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    Transaction transaction = new Transaction();
                    transaction.setTransactionId(result.getLong("transaction_id"));
                    transaction.setAccountNumber(result.getString("account_number"));
                    transaction.setTransactionType(result.getString("transaction_type"));
                    transaction.setAmount(result.getBigDecimal("amount"));
                    Timestamp timestamp = result.getTimestamp("transaction_date");
                    transaction.setTransactionDate(timestamp == null
                            ? null : timestamp.toLocalDateTime());
                    transaction.setDescription(result.getString("description"));
                    transactions.add(transaction);
                }
            }
        }
        return transactions;
    }
}
