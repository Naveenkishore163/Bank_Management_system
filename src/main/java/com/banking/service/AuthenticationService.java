package com.banking.service;

import com.banking.dao.CustomerDAO;
import com.banking.model.Customer;
import com.banking.util.PasswordUtil;
import com.banking.util.ValidationUtil;

import java.math.BigDecimal;

public class AuthenticationService {
    private final CustomerDAO customerDAO = new CustomerDAO();

    public Customer register(String fullName, String email, String phone,
                             String address, String password) throws Exception {
        if (ValidationUtil.isBlank(fullName) || ValidationUtil.isBlank(address)) {
            throw new BankingException("Name and address are required.");
        }
        if (!ValidationUtil.isValidEmail(email)) {
            throw new BankingException("Enter a valid email address.");
        }
        if (!ValidationUtil.isValidPhone(phone)) {
            throw new BankingException("Enter a valid phone number.");
        }
        if (!ValidationUtil.isStrongPassword(password)) {
            throw new BankingException("Password must contain at least 8 characters, including letters and digits.");
        }
        if (customerDAO.emailExists(email.trim())) {
            throw new BankingException("An account with this email already exists.");
        }

        Customer customer = new Customer();
        customer.setAccountNumber(customerDAO.generateAccountNumber());
        customer.setFullName(fullName.trim());
        customer.setEmail(email.trim().toLowerCase());
        customer.setPhone(phone.trim());
        customer.setAddress(address.trim());
        customer.setPasswordHash(PasswordUtil.hashPassword(password));
        customer.setBalance(BigDecimal.ZERO);

        if (!customerDAO.register(customer)) {
            throw new BankingException("Registration failed.");
        }
        return customer;
    }

    public Customer login(String accountNumber, String password) throws Exception {
        if (ValidationUtil.isBlank(accountNumber) || ValidationUtil.isBlank(password)) {
            throw new BankingException("Account number and password are required.");
        }
        Customer customer = customerDAO.findByAccountNumber(accountNumber.trim());
        if (customer == null || !PasswordUtil.verifyPassword(password, customer.getPasswordHash())) {
            throw new BankingException("Invalid account number or password.");
        }
        return customer;
    }
}
