package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthTestController {

    @GetMapping("/health-success")
    public ResponseEntity<String> success() {

        return ResponseEntity.ok("Service is Healthy");

    }

    @GetMapping("/health-fail")
    public ResponseEntity<String> fail() {

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body("Service Down");

    }

    @GetMapping("/health-unauthorized")
    public ResponseEntity<String> unauthorized() {

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Unauthorized");

    }

    @GetMapping("/health-forbidden")
    public ResponseEntity<String> forbidden() {

        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body("Forbidden");

    }

}