package com.banking.service;

import com.banking.model.Customer;
import com.banking.model.Transaction;

import java.math.BigDecimal;
import java.util.List;

public interface BankingOperations {
    void deposit(String accountNumber, BigDecimal amount) throws Exception;
    void withdraw(String accountNumber, BigDecimal amount) throws Exception;
    void transfer(String senderAccount, String receiverAccount, BigDecimal amount) throws Exception;
    Customer getAccount(String accountNumber) throws Exception;
    List<Transaction> getTransactions(String accountNumber) throws Exception;
}
