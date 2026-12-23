package com.zabed.bank.dto;

public record CustomerStats(
        int accountNumber,
        String accountType,
        double balance) {
}
