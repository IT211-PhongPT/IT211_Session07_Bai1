package com.example.it211_session7_bai1.service;

import org.springframework.stereotype.Service;

@Service
public class TransactionService {


    public boolean processPayment(String accountNumber, double amount) {
        System.out.println("SERVICE: Đang xử lý thanh toán cho tài khoản " + accountNumber
                + " với số tiền " + amount);
        try {
            Thread.sleep(150); // Mô phỏng thời gian xử lý I/O
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return true;
    }

    public boolean transferFunds(String fromAccount, String toAccount, double amount) {
        System.out.println("SERVICE: Đang chuyển " + amount
                + " từ tài khoản " + fromAccount + " sang " + toAccount);
        try {
            Thread.sleep(200); // Mô phỏng thời gian xử lý chuyển khoản
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return true;
    }

    public double checkBalance(String accountNumber) {
        System.out.println("SERVICE: Đang kiểm tra số dư tài khoản " + accountNumber);
        try {
            Thread.sleep(50); // Mô phỏng truy vấn database
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return 5_000_000.00;
    }
}