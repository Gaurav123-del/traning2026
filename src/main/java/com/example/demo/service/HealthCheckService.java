package com.example.demo.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

@Service
public class HealthCheckService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private EmailService emailService;

    @Value("${health.url}")
    private String healthUrl;

    public void checkHealth() {

        int maxRetry = 3;

        for (int attempt = 1; attempt <= maxRetry; attempt++) {

            try {

                ResponseEntity<String> response =
                        restTemplate.getForEntity(healthUrl, String.class);

                HttpStatusCode status = response.getStatusCode();

                if (status.value() == 200) {
                    System.out.println("Service is Healthy.");
                    return;
                }

            } catch (HttpStatusCodeException ex) {

                int statusCode = ex.getStatusCode().value();

                System.out.println("Attempt " + attempt +
                        " Failed with Status : " + statusCode);

                if (statusCode == 401 ||
                        statusCode == 403 ||
                        statusCode == 503) {

                    if (attempt == maxRetry) {

                        emailService.sendAlert(
                                "Health Check Failed",
                                "Service URL : " + healthUrl +
                                        "\nStatus Code : " + statusCode +
                                        "\nTime : " + LocalDateTime.now()
                        );

                        return;
                    }

                    sleep();
                } else {
                    return;
                }

            } catch (Exception ex) {

                System.out.println("Attempt " + attempt +
                        " Failed : " + ex.getMessage());

                if (attempt == maxRetry) {

                    emailService.sendAlert(
                            "Health Check Failed",
                            "Service URL : " + healthUrl +
                                    "\nReason : " + ex.getMessage() +
                                    "\nTime : " + LocalDateTime.now()
                    );

                    return;
                }

                sleep();
            }
        }
    }

    private void sleep() {

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }
}