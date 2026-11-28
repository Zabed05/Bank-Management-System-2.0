package com.zabed.bank.controller;

import com.zabed.bank.model.Account;
import com.zabed.bank.model.Customer;
import com.zabed.bank.model.Transaction;
import com.zabed.bank.service.BankService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins = "*")
public class AccountController {

    private final BankService bankService;

    public AccountController(BankService bankService) {
        this.bankService = bankService;
    }

    // Get all accounts
    @GetMapping
    public List<Account> getAllAccounts() {
        return bankService.getAllAccounts();
    }

    // Create account
    @PostMapping
    public Account createAccount(@RequestBody CreateAccountRequest request) {

        return bankService.createAccount(
                request.getCustomer(),
                request.getAccountType(),
                request.getInitialBalance()
        );
    }

    // Deposit Money
    @PostMapping("/{accountNumber}/deposit")
    public Account deposit(
            @PathVariable int accountNumber,
            @RequestBody AmountRequest request) throws Exception {

        return bankService.deposit(
                accountNumber,
                request.getAmount()
        );
    }

    // Withdraw Money
    @PostMapping("/{accountNumber}/withdraw")
    public Account withdraw(
            @PathVariable int accountNumber,
            @RequestBody AmountRequest request) throws Exception {

        return bankService.withdraw(
                accountNumber,
                request.getAmount()
        );
    }

    // Get Account by Account Number
    @GetMapping("/{accountNumber}")
    public Account getAccount(
            @PathVariable int accountNumber) {

        return bankService.findAccount(accountNumber);
    }

    // Delete Account
    @DeleteMapping("/{accountNumber}")
    public String deleteAccount(
            @PathVariable int accountNumber) {

        bankService.deleteAccount(accountNumber);

        return "Account deleted successfully!";
    }

    // Get Transaction History
    @GetMapping("/{accountNumber}/transactions")
    public List<Transaction> getTransactionHistory(
            @PathVariable int accountNumber) {

        Account account = bankService.findAccount(accountNumber);

        return account.getTransactions();
    }

    // Transfer Money
    @PostMapping("/transfer")
    public String transferMoney(
            @RequestBody TransferRequest request) throws Exception {

        bankService.transferMoney(
                request.getSenderAccountNumber(),
                request.getReceiverAccountNumber(),
                request.getAmount()
        );

        return "Money transferred successfully!";
    }

    // Request data class
    public static class CreateAccountRequest {

        private Customer customer;
        private String accountType;
        private double initialBalance;

        public Customer getCustomer() {
            return customer;
        }

        public void setCustomer(Customer customer) {
            this.customer = customer;
        }

        public String getAccountType() {
            return accountType;
        }

        public void setAccountType(String accountType) {
            this.accountType = accountType;
        }

        public double getInitialBalance() {
            return initialBalance;
        }

        public void setInitialBalance(double initialBalance) {
            this.initialBalance = initialBalance;
        }
    }

    public static class AmountRequest {

        private double amount;

        public double getAmount() {
            return amount;
        }

        public void setAmount(double amount) {
            this.amount = amount;
        }
    }

    public static class TransferRequest {

        private int senderAccountNumber;
        private int receiverAccountNumber;
        private double amount;

        public int getSenderAccountNumber() {
            return senderAccountNumber;
        }

        public void setSenderAccountNumber(int senderAccountNumber) {
            this.senderAccountNumber = senderAccountNumber;
        }

        public int getReceiverAccountNumber() {
            return receiverAccountNumber;
        }

        public void setReceiverAccountNumber(int receiverAccountNumber) {
            this.receiverAccountNumber = receiverAccountNumber;
        }

        public double getAmount() {
            return amount;
        }

        public void setAmount(double amount) {
            this.amount = amount;
        }
    }
}