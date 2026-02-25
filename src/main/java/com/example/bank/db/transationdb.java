package com.example.bank.db;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.bank.model.Transaction;


@Repository
public interface transationdb extends JpaRepository<Transaction, Integer> {

    List<Transaction> findByFromAccount(Long fromAccount);

} 
