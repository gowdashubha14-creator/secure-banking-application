package com.shubha.securebankingsystem.service;

import java.util.*;

import com.shubha.securebankingsystem.User;

public class BankService {

    private List<User> users = new ArrayList<>();
    private User loggedInUser;
    private int otp;

    public BankService() {
        users.add(new User("admin", "1234", 5000));
        users.add(new User("tejashwini", "Welcome@1234", 3000));
        users.add(new User("sahana", "pass123", 7000));
    }

    public boolean login(String username, String password) {
        for (User u : users) {
            if (username.equals(u.getUsername()) && u.validatePassword(password)) {
                loggedInUser = u;
                return true;
            }
        }
        return false;
    }

    public int generateOTP() {
        otpService otpService = new otpService();
        otp = otpService.generateOTP();
        return otp;
    }

    public boolean verifyOTP(int enteredOtp) {
        otpService otpService = new otpService();
        return otpService.verifyOTP(otp, enteredOtp);
    }

    public double getBalance() {
        return loggedInUser.getBalance();
    }

    public String deposit(double amount) {
        if (amount > 0) {
            loggedInUser.deposit(amount);
            return "Deposit successful";
        }
        return "Invalid amount";
    }

    public String withdraw(double amount) {
        if (loggedInUser.withdraw(amount)) {
            return "Withdrawal successful";
        }
        return "Invalid or insufficient balance";
    }
    public void logout() {
        loggedInUser = null;
    }
}