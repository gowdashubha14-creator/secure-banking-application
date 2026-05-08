package com.shubha.securebankingsystem.service;

import java.util.Random;

public class otpService {

    public int generateOTP() {
        Random rand = new Random();
        return 100000 + rand.nextInt(900000);
    }

    public boolean verifyOTP(int generatedOTP, int enteredOTP) {
        return generatedOTP == enteredOTP;
    }
}