package com.zabed.bank.controller;

import com.zabed.bank.dto.CustomerStats;
import com.zabed.bank.dto.DashboardStats;
import com.zabed.bank.service.DashboardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {
    private DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService){
        this.dashboardService = dashboardService;
    }

    @GetMapping("/stats")
    public DashboardStats getStats(){
        return dashboardService.getDashboardStats();
    }

    @GetMapping("/customer-stats/{customerId}")
    public List<CustomerStats> getCustomerStats(
            @PathVariable String customerId) {

        return dashboardService.getCustomerStats(customerId);
    }
}
