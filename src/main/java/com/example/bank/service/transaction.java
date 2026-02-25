package com.example.bank.service;

import com.example.bank.db.bankdb;
import com.example.bank.db.transationdb;
import com.example.bank.model.Transaction;
import com.example.bank.model.bank;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Scanner;

@Service
public class transaction {

    @Autowired
    private transationdb transactionRepository;

    @Autowired
    private bankdb bankRepository;

    private Scanner sc = new Scanner(System.in);

    public void getTransactionHistory() {

        System.out.println("Enter account number to view transaction history:");
        String accountNumber = sc.nextLine();

        bank account = bankRepository.findByAccountnumber(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }
        List<Transaction> transactions = transactionRepository.findByFromAccount(Long.parseLong(accountNumber));
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            System.out.println("--- Transaction History ---");
            for (Transaction t : transactions) {
                System.out.println("ID: " + t.getId() + " | Type: " + t.getType() + 
                                   " | Amount: " + t.getAmount() + " | From: " + t.getFromAccount() + 
                                   " | To: " + t.getToAccount() + " | Date: " + t.getTransactionDate());
            }
        }
    }
}
