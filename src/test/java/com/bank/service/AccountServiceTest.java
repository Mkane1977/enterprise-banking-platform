package com.bank.service;

import com.bank.model.Customer;
import com.bank.model.BankAccount;
import com.bank.repository.AccountRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class AccountServiceTest {

    @Test
    void shouldOpenCheckingAccount() {

        // Arrange

        Customer customer = new Customer(1,"John");
        AccountRepository accountRepository = new AccountRepository();
        AccountService accountService = new AccountService(accountRepository);




        // Act
        BankAccount account = accountService.openAccount(customer);

        BankAccount savedAccount =
                accountRepository.findByAccountNumber(1001);


        // Assert
        assertEquals(1001, account.getAccountNumber());
        assertEquals("Checking", account.getAccountType());
        assertEquals(0, account.getBalance().compareTo(BigDecimal.ZERO));
        assertSame(customer, account.getOwner());
       assertSame(account, savedAccount);
    }


    @Test
    void shouldAssignDifferentAccountNumbers() {
        Customer customer = new Customer(1, "John");
        Customer customer2 = new Customer(2, "Jeff");
        AccountRepository accountRepository = new AccountRepository();

        AccountService accountService = new AccountService(accountRepository);


        BankAccount account = accountService.openAccount(customer);
        BankAccount account2 = accountService.openAccount(customer2);

        assertEquals(1001, account.getAccountNumber());
        assertEquals(1002, account2.getAccountNumber());



    }

    @Test
    void shouldFindExistingAccount() {

        // Arrange
        Customer customer = new Customer(1, "Jason");
        AccountRepository repository = new AccountRepository();
        AccountService service = new AccountService(repository);

        BankAccount originalAccount = service.openAccount(customer);

        // Act
        BankAccount foundAccount = service.findAccount(originalAccount.getAccountNumber());

        // Assert
        assertSame(originalAccount, foundAccount);
    }


    @Test
    void shouldReturnNullWhenAccountDoesNotExist() {
        AccountRepository repository = new AccountRepository();
        AccountService service = new AccountService(repository);

       BankAccount findAccount = service.findAccount(9999);

        assertNull(findAccount);


    }

}