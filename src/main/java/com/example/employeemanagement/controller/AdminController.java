package com.example.employeemanagement.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')") // Optional but reinforces method-level check
public class AdminController {
    @GetMapping("/dashboard")
    public String dashboard() {
        return "Welcome Admin!";
    }

    @GetMapping("/secret")
    @PreAuthorize("hasRole('ADMIN')") // Ensures only ADMIN can access
    public String secretAdminData() {
        return "🔐 This is secret admin data!";
    }
}

