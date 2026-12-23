package com.zabed.bank.service;

import com.zabed.bank.model.*;
import com.zabed.bank.exception.*;

import com.zabed.bank.repository.AccountRepository;
import com.zabed.bank.repository.CustomerRepository;
import com.zabed.bank.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class BankService {

    private AccountRepository accountRepository;
    private CustomerRepository customerRepository;
    private TransactionRepository transactionRepository;


    public BankService(AccountRepository accountRepository,
                       CustomerRepository customerRepository,
                       TransactionRepository transactionRepository){

        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
        this.transactionRepository = transactionRepository;
    }

    // Generate Account Number
    public int generateAccountNumber() {
        return accountRepository.findAll()
                .stream()
                .mapToInt(Account::getAccountNumber)
                .max()
                .orElse(1000) + 1;
    }

    // Create Account
    public Account createAccount(
            Customer customer,
            String accountType,
            double balance) {

        if (customer.getCustomerId() == null ||
                customer.getCustomerId().isEmpty()) {

            long nextId = customerRepository.count() + 1;

            customer.setCustomerId(
                    String.format("C%03d", nextId)
            );
        }

        customerRepository.save(customer);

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
            throw new IllegalArgumentException("Invalid account type");
        }

        return accountRepository.save(account);
    }

    // Find Account
    public Account findAccount(int accountNumber) {

        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new IllegalArgumentException("Account not found"));
    }

    // Get All Accounts
    public List<Account> getAllAccounts() {
        List<Account> accounts = accountRepository.findAll();
        return accounts;
    }

    // Get all Customers
    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }

    // Deposit
    public Account deposit(int accountNumber, double amount)
            throws InvalidAmountException {

        Account account = findAccount(accountNumber);

        account.deposit(amount);

        return accountRepository.save(account);
    }

    // Withdraw
    public Account withdraw(int accountNumber, double amount)
            throws InvalidAmountException,
            InsufficientBalanceException {

        Account account = findAccount(accountNumber);

        account.withdraw(amount);

        return accountRepository.save(account);
    }

    // Delete Account
    public void deleteAccount(int accountNumber) {

        Account account = findAccount(accountNumber);

        accountRepository.delete(account);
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

        accountRepository.save(sender);
        accountRepository.save(receiver);
    }

    // Get All Unique Customers
    public List<Customer> getCustomersWithAccount() {

        Map<String, Customer> customers = new LinkedHashMap<>();

        for (Account account : accountRepository.findAll()) {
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
        return transactionRepository.findAll();
    }

    // Get Transactions By Account Number
    public List<Transaction> getTransactionsByAccount(int accountNumber) {
        return transactionRepository
                .findByAccountAccountNumber(accountNumber);
    }
}