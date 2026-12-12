package com.banking.dao;

import com.banking.config.DatabaseConnection;
import com.banking.model.Customer;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class CustomerDAO {
    public String generateAccountNumber() {
        return "AC" + System.currentTimeMillis() % 1_000_000_000L
                + UUID.randomUUID().toString().replace("-", "").substring(0, 6).toUpperCase();
    }

    public boolean emailExists(String email) throws SQLException {
        String sql = "SELECT 1 FROM customers WHERE email = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            try (ResultSet result = statement.executeQuery()) {
                return result.next();
            }
        }
    }

    public boolean register(Customer customer) throws SQLException {
        String sql = "INSERT INTO customers "
                + "(account_number, full_name, email, phone, address, password_hash, balance) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, customer.getAccountNumber());
            statement.setString(2, customer.getFullName());
            statement.setString(3, customer.getEmail());
            statement.setString(4, customer.getPhone());
            statement.setString(5, customer.getAddress());
            statement.setString(6, customer.getPasswordHash());
            statement.setBigDecimal(7, customer.getBalance());
            return statement.executeUpdate() == 1;
        }
    }

    public Customer findByAccountNumber(String accountNumber) throws SQLException {
        String sql = "SELECT * FROM customers WHERE account_number = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, accountNumber);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? mapCustomer(result) : null;
            }
        }
    }

    public Customer findByAccountNumber(Connection connection, String accountNumber,
                                        boolean lockForUpdate) throws SQLException {
        String sql = "SELECT * FROM customers WHERE account_number = ?";
        if (lockForUpdate) {
            sql += " FOR UPDATE";
        }
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, accountNumber);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? mapCustomer(result) : null;
            }
        }
    }

    public boolean updateBalance(Connection connection, String accountNumber,
                                 BigDecimal newBalance) throws SQLException {
        String sql = "UPDATE customers SET balance = ? "
                + "WHERE account_number = ? AND ? >= 0";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setBigDecimal(1, newBalance);
            statement.setString(2, accountNumber);
            statement.setBigDecimal(3, newBalance);
            return statement.executeUpdate() == 1;
        }
    }

    private Customer mapCustomer(ResultSet result) throws SQLException {
        Customer customer = new Customer();
        customer.setCustomerId(result.getLong("customer_id"));
        customer.setAccountNumber(result.getString("account_number"));
        customer.setFullName(result.getString("full_name"));
        customer.setEmail(result.getString("email"));
        customer.setPhone(result.getString("phone"));
        customer.setAddress(result.getString("address"));
        customer.setPasswordHash(result.getString("password_hash"));
        customer.setBalance(result.getBigDecimal("balance"));
        return customer;
    }
}
