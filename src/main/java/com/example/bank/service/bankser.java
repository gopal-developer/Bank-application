package com.example.bank.service;

import com.example.bank.model.bank;
import com.example.bank.model.Transaction;
import com.example.bank.db.bankdb;
import com.example.bank.db.transationdb;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.sql.Time;
import java.util.Scanner;



@Service

public class bankser  {

        Scanner sc = new Scanner(System.in);

        @Autowired
        private bankdb bankRepository;

        @Autowired
        private transationdb transactiondb;

        

    public void createAccount() {
        System.out.println("Enter your name:");
        String name = sc.nextLine();
        
        String accountNumber = generateNextAccountNumber();
        System.out.println("Account number generated: " + accountNumber);

        Time currentTime = new Time(System.currentTimeMillis());
        
        bank newAccount = new bank(0, accountNumber, name, 0.0, currentTime.toString());
        bankRepository.save(newAccount);

        System.out.println("Account created successfully!");

        bank b = bankRepository.findByAccountnumber(accountNumber);
        System.out.println("Account Details:");
        System.out.println("Account Number: " + b.getAccountnumber());
        System.out.println("Name: " + b.getName());
        System.out.println("Balance: " + b.getBalance());
        System.out.println("Created Time: " + b.getTime());
    }
    
   

    private String generateNextAccountNumber() {
        bank lastAccount = bankRepository.findLastAccount();
        
        if (lastAccount == null) {
            // First account
            return "10001";
        }
        
        // Get the last account number and increment by 1
        String lastAccountNumber = lastAccount.getAccountnumber();
        long lastNumber = Long.parseLong(lastAccountNumber);
        long nextNumber = lastNumber + 1;
        
        return String.valueOf(nextNumber);
    }

    public void deposit() {
        System.out.println("Enter your account number:");
        String accountNumber = sc.nextLine();

        System.out.println("Enter the amount to deposit:");
        int amount = sc.nextInt();
        sc.nextLine(); // Consume the newline
        if(amount <= 0){
            System.out.println("Invalid amount. Please enter a positive number.");
            return;
        }

        bank account = bankRepository.findByAccountnumber(accountNumber);
        if(account == null){
            System.out.println("Account not found.");
            return;
        }

       
        double newBalance = account.getBalance() + amount;
        account.setBalance(newBalance);
        bankRepository.save(account);
        Transaction transaction = new Transaction(0, "Deposit", (double)amount, accountNumber, accountNumber, new Time(System.currentTimeMillis()).toString());
        transactiondb.save(transaction);
        
        System.out.println("Deposit successful. New balance: " + newBalance);
    }

    public void withdraw() {
          System.out.println("Enter your account number:");
        String accountNumber = sc.nextLine();

        System.out.println("Enter the amount to withdraw:");
        int amount = sc.nextInt();
        sc.nextLine(); // Consume the newline
        if(amount <= 0){
            System.out.println("Invalid amount. Please enter a positive number.");
            return;
        }

        bank account = bankRepository.findByAccountnumber(accountNumber);
        if(account == null){
            System.out.println("Account not found.");
            return;
        }
        if(account.getBalance() < amount){
            System.out.println("Insufficient balance.");
            return;
        }
        double newBalance = account.getBalance() - amount;
        account.setBalance(newBalance);
        bankRepository.save(account);
        Transaction transaction = new Transaction(0, "Withdraw", (double)amount, accountNumber, accountNumber, new Time(System.currentTimeMillis()).toString());
        transactiondb.save(transaction);
        System.out.println("Withdrawal successful. New balance: " + newBalance);
    }



    public void transfer() {
        System.out.println("Enter your account number:");
        String fromAccountNumber = sc.nextLine();

        System.out.println("Enter the recipient's account number:");
        String toAccountNumber = sc.nextLine();

        System.out.println("Enter the amount to transfer:");
        int amount = sc.nextInt();
        sc.nextLine(); // Consume the newline
        if(amount <= 0){
            System.out.println("Invalid amount. Please enter a positive number.");
            return;
        }

        bank fromAccount = bankRepository.findByAccountnumber(fromAccountNumber);
        bank toAccount = bankRepository.findByAccountnumber(toAccountNumber);

        if(fromAccount == null || toAccount == null){
            System.out.println("One or both accounts not found.");
            return;
        }
        if(fromAccount.getBalance() < amount){
            System.out.println("Insufficient balance in the sender's account.");
            return;
        }

        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);

        bankRepository.save(fromAccount);
        bankRepository.save(toAccount);

        Transaction transaction = new Transaction(0, "Transfer", (double)amount,fromAccountNumber, toAccountNumber, new Time(System.currentTimeMillis()).toString());
        transactiondb.save(transaction);

        System.out.println("Transfer successful. New balance of sender: " + fromAccount.getBalance());
    }



    public void checkBalance() {
        System.out.println("Enter your account number:");
        String accountNumber = sc.nextLine();

        bank account = bankRepository.findLastAccount(accountNumber);
        if(account == null){
            System.out.println("Account not found.");
            return;
        }

        System.out.println("Current balance: " + account.getBalance());
    }

   

    
}