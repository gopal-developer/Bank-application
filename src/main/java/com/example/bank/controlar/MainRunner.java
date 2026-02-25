package com.example.bank.controlar;

import java.util.Scanner;
import org.springframework.stereotype.Component;
import org.springframework.boot.CommandLineRunner;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.bank.service.bankser;
import com.example.bank.service.transaction;



@Component   
public class MainRunner implements CommandLineRunner {

    @Autowired
    private bankser bankService;

    @Autowired
    private transaction transactionService;

    private Scanner sc = new Scanner(System.in);

    public void run(String... args) {

        System.out.println("===== Banking Console Started =====");

        while (true) {
            System.out.println("\n1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Transaction History");
            System.out.println("6. Check Balance");
            System.out.println("7. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    bankService.createAccount();
                    break;
                case 2:
                    bankService.deposit();
                    break;
                case 3:
                    bankService.withdraw();
                    break;
                case 4:
                    bankService.transfer();
                    break;
                case 5:
                    transactionService.getTransactionHistory();
                    break;
                case 6:
                    bankService.checkBalance();
                    break;
                case 7:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
