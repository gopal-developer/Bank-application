package com.example.bank.db;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.bank.model.bank;


@Repository

public interface bankdb  extends JpaRepository<bank, Integer> {

    @Query(value = "SELECT * FROM bank ORDER BY id DESC LIMIT 1", nativeQuery = true)
    bank findLastAccount();


        @Query(value = "SELECT * FROM bank ORDER BY id DESC LIMIT 1", nativeQuery = true)
    bank findLastAccount(String accountnumber);

    bank findByAccountnumber(String accountnumber);

}
