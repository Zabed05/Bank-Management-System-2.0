package com.zabed.bank.service;

import com.zabed.bank.dto.CustomerStats;
import com.zabed.bank.dto.DashboardStats;
import com.zabed.bank.model.Account;
import com.zabed.bank.repository.AccountRepository;
import com.zabed.bank.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DashboardService {
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    public DashboardService(AccountRepository accountRepository, CustomerRepository customerRepository) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
    }

    public DashboardStats getDashboardStats(){
        long accounts = accountRepository.count();

        long customers = customerRepository.count();

        double amounts = accountRepository.findAll()
                .stream()
                .mapToDouble(Account::getBalance)
                .sum();

        return new DashboardStats(accounts, customers, amounts);
    }

    public List<CustomerStats> getCustomerStats(String customerId) {

        List<Account> accounts =
                accountRepository.findByCustomer_CustomerId(customerId);

        List<CustomerStats> stats = new ArrayList<>();

        for (Account account : accounts) {
            stats.add(new CustomerStats(
                    account.getAccountNumber(),
                    account.getAccountType(),
                    account.getBalance()
            ));
        }

        return stats;
    }
}
