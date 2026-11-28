package com.zabed.bank.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private static int nextTransactionId = 10001;

    private int transactionId;
    private int accountNumber;
    private String transactionType;
    private double amount;
    private LocalDate date;
    private LocalTime time;

    public Transaction(int accountNumber, String transactionType, double amount){
        this.transactionId = nextTransactionId++;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.date = LocalDate.now();
        this.time = LocalTime.now();
    }

    public int getTransactionId() {
        return transactionId;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    // Display Transacton
    public void displayTransaction(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Type  : " + transactionType);
        System.out.println("Amount : " + amount);
        System.out.println("Date :" + date.format(formatter));
        System.out.println("Time :" + time);
    }
}