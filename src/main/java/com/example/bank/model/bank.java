package com.example.bank.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
 @Data
@AllArgsConstructor
@NoArgsConstructor

public class bank {

      
       @GeneratedValue(strategy = GenerationType.IDENTITY)
       @Id
       private int id;
       private String  accountnumber;
       private String name;
       private double balance;
       private String time;


}
 