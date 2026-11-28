package com.zabed.bank.controller;

import com.zabed.bank.model.Customer;
import com.zabed.bank.service.BankService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "*")
public class CustomerController {

    private final BankService bankService;

    public CustomerController(BankService bankService) {
        this.bankService = bankService;
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return bankService.getAllCustomers();
    }
}