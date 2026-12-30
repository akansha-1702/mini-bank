package com.minibank.mini_bank;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;

@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private String ownerName;
    private BigDecimal balance;

    public Account(String ownerName) {
        this.ownerName = ownerName;
        this.balance = BigDecimal.ZERO;
    }

    protected Account() {

    }

    public BigDecimal getBalance() {
        return balance;
    }

    public Long getId() {
        return id;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void deposit(BigDecimal amount){
        checkPositive(amount);
        this.balance=this.balance.add(amount);
    }

    public void withdraw(BigDecimal amount){
        checkPositive(amount);
        if(balance.compareTo(amount)<0){
            throw new IllegalArgumentException("Not enough balance");
        }
        this.balance=this.balance.subtract(amount);
    }


 private void checkPositive(BigDecimal amount){
     if(amount.compareTo(BigDecimal.ZERO)<=0){
         throw new IllegalArgumentException("Amount should be greater than 0");
     }
 }
}
