CREATE DATABASE IF NOT EXISTS banking_db
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE banking_db;

CREATE TABLE IF NOT EXISTS customers (
    customer_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    account_number VARCHAR(20) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    address VARCHAR(255) NOT NULL,
    password_hash VARCHAR(100) NOT NULL,
    balance DECIMAL(15,2) NOT NULL DEFAULT 0.00,
    PRIMARY KEY (customer_id),
    UNIQUE KEY uk_customers_account_number (account_number),
    UNIQUE KEY uk_customers_email (email),
    CONSTRAINT chk_customers_balance CHECK (balance >= 0)
);

CREATE TABLE IF NOT EXISTS transactions (
    transaction_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    account_number VARCHAR(20) NOT NULL,
    transaction_type VARCHAR(30) NOT NULL,
    amount DECIMAL(15,2) NOT NULL,
    transaction_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    description VARCHAR(255) NOT NULL,
    PRIMARY KEY (transaction_id),
    KEY idx_transactions_account_number (account_number),
    CONSTRAINT fk_transactions_customer
        FOREIGN KEY (account_number)
        REFERENCES customers(account_number)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT chk_transactions_amount CHECK (amount > 0)
);
