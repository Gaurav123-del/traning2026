package com.example.demo.scheduler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.demo.service.HealthCheckService;

@Component
public class HealthScheduler {

    @Autowired
    private HealthCheckService healthCheckService;

    // Runs every 5 minutes
    @Scheduled(fixedRate = 300000)
    public void runHealthCheck() {

        System.out.println("Running Health Check...");

        healthCheckService.checkHealth();

    }
}