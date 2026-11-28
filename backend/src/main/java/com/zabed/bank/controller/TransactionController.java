package com.zabed.bank.controller;

import com.zabed.bank.model.Transaction;
import com.zabed.bank.service.BankService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*")
public class TransactionController {

    private final BankService bankService;

    public TransactionController(BankService bankService) {
        this.bankService = bankService;
    }

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return bankService.getAllTransactions();
    }
}