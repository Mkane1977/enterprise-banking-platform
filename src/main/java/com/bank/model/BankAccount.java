package com.bank.model;

import java.math.BigDecimal;

public class BankAccount {

    private int accountNumber;
    private String accountType;
    private BigDecimal balance;
    private Customer owner;


   public BankAccount(int accountNumber, String accountType, Customer owner) {
       if(owner==null){
           throw new IllegalArgumentException("Owner is null");

       }
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.owner = owner;
        this.balance = BigDecimal.ZERO;

    }
    public int getAccountNumber() {
       return accountNumber;

    }
    public String getAccountType() {
       return accountType;

    }
    public BigDecimal getBalance() {
       return balance;

    }
    public void setBalance(BigDecimal balance) {
       this.balance = balance;
    }
    public Customer getOwner() {
       return owner;
    }
}
