package com.example.it211_session7_bai1;

import com.example.it211_session7_bai1.service.TransactionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class It211Session7Bai1Application {

    public static void main(String[] args) {
        SpringApplication.run(It211Session7Bai1Application.class, args);
    }

    @Bean
    public CommandLineRunner demo(TransactionService transactionService) {
        return args -> {
            System.out.println("===== BẮT ĐẦU DEMO GIAO DỊCH =====\n");

            transactionService.processPayment("VCB-001-2024", 500_000.00);
            System.out.println();

            transactionService.transferFunds("VCB-001-2024", "TCB-002-2024", 1_000_000.00);
            System.out.println();

            double balance = transactionService.checkBalance("VCB-001-2024");
            System.out.println("Số dư hiện tại: " + balance);
            System.out.println();

            System.out.println("===== KẾT THÚC DEMO =====");
        };
    }
}