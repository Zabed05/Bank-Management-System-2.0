package com.zabed.bank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Entity
public class Transaction {
    private static int nextTransactionId = 10001;

    @Id
    private int transactionId;
    private String transactionType;
    private double amount;
    private LocalDate date;
    private LocalTime time;

    @ManyToOne
    @JoinColumn(name = "account_id")
    @JsonIgnore
    private Account account;

    public Transaction(){

    }

    public Transaction(Account account, String transactionType, double amount){
        this.transactionId = nextTransactionId++;
        this.account = account;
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

    public Account getAccount(){
        return account;
    }
    public int getAccountNumber() {
        if(account == null) return 0;
        return account.getAccountNumber();
    }

    // Display Transacton
    public void displayTransaction(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Account Number: " + getAccountNumber());
        System.out.println("Type  : " + transactionType);
        System.out.println("Amount : " + amount);
        System.out.println("Date :" + date.format(formatter));
        System.out.println("Time :" + time);
    }
}