package com.bank.repository;
import java.util.Map;
import java.util.HashMap;
import com.bank.model.BankAccount;

public class AccountRepository {
   private final  Map<Integer, BankAccount> accounts = new HashMap<>();
    private int nextAccountNumber = 1001;

   // public AccountRepository() {}
    public void save(BankAccount account) {

        if(accounts.containsKey(account.getAccountNumber()) ) {
            throw new IllegalArgumentException("Account number exists");

        }
        // Your implementation
        accounts.put(account.getAccountNumber(), account);

    }
    public int allocateAccountNumber() {

        // Find the next unused account number
        while (accounts.containsKey(nextAccountNumber)) {
            nextAccountNumber++;



        }
        int allocatedAccountNumber = nextAccountNumber;
        nextAccountNumber++;
        return allocatedAccountNumber;


    }


    public BankAccount findByAccountNumber(int accountNumber) {
        return accounts.get(accountNumber);


    }

}
