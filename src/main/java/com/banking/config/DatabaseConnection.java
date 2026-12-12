package com.banking.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DatabaseConnection {
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = DatabaseConnection.class.getClassLoader()
                .getResourceAsStream("database.properties")) {
            if (input == null) {
                throw new IllegalStateException("database.properties was not found in resources.");
            }
            PROPERTIES.load(input);
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (IOException | ClassNotFoundException exception) {
            throw new ExceptionInInitializerError(exception);
        }
    }

    private DatabaseConnection() {
    }

    public static Connection getConnection() throws SQLException {
        String url = firstConfigured(
                System.getenv("DB_URL"), PROPERTIES.getProperty("db.url"));
        String username = firstConfigured(
                System.getenv("DB_USERNAME"), PROPERTIES.getProperty("db.username"));
        String password = firstConfigured(
                System.getenv("DB_PASSWORD"), PROPERTIES.getProperty("db.password", ""));

        if (url == null || url.isBlank()) {
            throw new SQLException("Database URL is missing from database.properties.");
        }
        if (username == null || username.isBlank()) {
            throw new SQLException("Database username is missing.");
        }

        return DriverManager.getConnection(url, username, password);
    }

    private static String firstConfigured(String environmentValue, String propertyValue) {
        return environmentValue != null && !environmentValue.isBlank()
                ? environmentValue : propertyValue;
    }
}
