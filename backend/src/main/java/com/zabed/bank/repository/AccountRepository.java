
package com.zabed.bank.repository;

import com.zabed.bank.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByAccountNumber(int accountNumber);

    List<Account> findByCustomer_CustomerId(String customerId);
}
