package com.shubha.securebankingsystem.controller;

import org.springframework.web.bind.annotation.*;
import com.shubha.securebankingsystem.service.BankService;
import java.util.*;

@RestController
@CrossOrigin
public class AuthController {

    BankService bankService = new BankService();

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> data) {

        Map<String, Object> response = new HashMap<>();

        if (bankService.login(data.get("username"), data.get("password"))) {
            int otp = bankService.generateOTP();

            response.put("status", "success");
            response.put("otp", otp);
        } else {
            response.put("status", "fail");
        }

        return response;
    }

    @PostMapping("/verify-otp")
    public Map<String, String> verifyOTP(@RequestBody Map<String, Integer> data) {

        Map<String, String> response = new HashMap<>();

        if (bankService.verifyOTP(data.get("otp"))) {
            response.put("status", "success");
        } else {
            response.put("status", "fail");
        }

        return response;
    }

    @GetMapping("/balance")
    public double getBalance() {
        return bankService.getBalance();
    }

    @PostMapping("/deposit")
    public String deposit(@RequestBody Map<String, Double> data) {
        return bankService.deposit(data.get("amount"));
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestBody Map<String, Double> data) {
        return bankService.withdraw(data.get("amount"));
    }
    @PostMapping("/logout")
    public String logout() {
        bankService.logout();
        return "Logged out successfully";
    }
}