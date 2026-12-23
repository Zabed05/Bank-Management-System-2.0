package com.zabed.bank.controller;

import com.zabed.bank.model.Customer;
import com.zabed.bank.repository.CustomerRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    private final CustomerRepository customerRepository;

    public AuthController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @PostMapping("/admin-login")
    public String login(@RequestBody LoginRequest request) {

        if ("admin".equals(request.getUsername()) &&
                "admin123".equals(request.getPassword())) {

            return "Login successful";
        }

        throw new RuntimeException("Invalid username or password");
    }

    @PostMapping("/customer-login")
    public String customerLogin(@RequestBody LoginRequest request) {

        Customer customer = customerRepository
                .findByCustomerId(request.getUsername())
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        return "Login successful";
    }

    public static class LoginRequest {

        private String username;
        private String password;

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }
}