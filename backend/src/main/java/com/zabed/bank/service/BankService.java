package com.zabed.bank.service;

import com.zabed.bank.model.*;
import com.zabed.bank.exception.*;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class BankService {

    private final List<Account> accounts = new ArrayList<>();

    private int nextAccountNumber = 1001;
    private int nextCustomerId = 1;

    // Generate Account Number
    public int generateAccountNumber() {
        return nextAccountNumber++;
    }

    // Create Account
    public Account createAccount(
            Customer customer,
            String accountType,
            double balance) {

        if (customer.getCustomerId() == null ||
                customer.getCustomerId().isEmpty()) {

            customer.setCustomerId(
                    String.format("C%03d", nextCustomerId++)
            );
        }
        int accountNumber = generateAccountNumber();

        Account account;

        if (accountType.equalsIgnoreCase("SAVINGS")) {
            account = new SavingsAccount(
                    accountNumber, balance, customer);
        }
        else if (accountType.equalsIgnoreCase("CURRENT")) {
            account = new CurrentAccount(
                    accountNumber, balance, customer);
        }
        else {
            throw new IllegalArgumentException(
                    "Invalid account type");
        }

        accounts.add(account);

        return account;
    }

    // Find Account
    public Account findAccount(int accountNumber) {

        return accounts.stream()
                .filter(account ->
                        account.getAccountNumber() == accountNumber)
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("Account not found"));
    }

    // Get All Accounts
    public List<Account> getAllAccounts() {
        return accounts;
    }

    // Deposit
    public Account deposit(int accountNumber, double amount)
            throws InvalidAmountException {

        Account account = findAccount(accountNumber);

        account.deposit(amount);

        return account;
    }

    // Withdraw
    public Account withdraw(int accountNumber, double amount)
            throws InvalidAmountException,
            InsufficientBalanceException {

        Account account = findAccount(accountNumber);

        account.withdraw(amount);

        return account;
    }

    // Delete Account
    public void deleteAccount(int accountNumber) {

        Account account = findAccount(accountNumber);

        accounts.remove(account);
    }

    // Transfer Money
    public void transferMoney(
            int senderAcc,
            int receiverAcc,
            double amount)
            throws InvalidAmountException,
            InsufficientBalanceException {

        Account sender = findAccount(senderAcc);
        Account receiver = findAccount(receiverAcc);

        if (sender == receiver) {
            throw new IllegalArgumentException(
                    "Cannot transfer to the same account");
        }

        sender.withdraw(amount);
        receiver.deposit(amount);
    }

    // Get All Unique Customers
    public List<Customer> getAllCustomers() {

        Map<String, Customer> customers = new LinkedHashMap<>();

        for (Account account : accounts) {
            Customer customer = account.getCustomer();

            if (customer != null) {
                customers.putIfAbsent(
                        customer.getCustomerId(),
                        customer
                );
            }
        }

        return new ArrayList<>(customers.values());
    }

    // Get All Transactions
    public List<Transaction> getAllTransactions() {

        List<Transaction> allTransactions = new ArrayList<>();

        for (Account account : accounts) {
            allTransactions.addAll(account.getTransactions());
        }

        return allTransactions;
    }
}