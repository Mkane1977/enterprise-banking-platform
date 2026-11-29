package com.bank.service;

import com.bank.model.BankAccount;
import com.bank.model.Customer;
import com.bank.repository.AccountRepository;

public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;}



    public BankAccount openAccount(Customer owner) {

        // Your implementation
        int accountNumber = accountRepository.allocateAccountNumber();
        BankAccount account = new BankAccount(accountNumber,"Checking",owner);
        accountRepository.save(account);
        return account;






    }


    public BankAccount findAccount(int accountNumber) {

        // Call the repository and return the BankAccount

        return accountRepository.findByAccountNumber(accountNumber);

    }

}
