package com.bank.repository;

import com.bank.repository.AccountRepository;
import com.bank.model.BankAccount;
import com.bank.model.Customer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountRepositoryTest {
    @Test
    void shouldRejectDuplicateAccountNumber() {

        // Arrange
        Customer customer = new Customer(1, "Test");
        BankAccount bankAccount = new BankAccount(12223, "Checking", customer);
        BankAccount bankAccount2 = new BankAccount(12223, "Checking", customer);
        Customer customer2 = new Customer(1, "Test");

        // Act
        AccountRepository accountRepository = new AccountRepository();

        accountRepository.save(bankAccount);

        // Assert
        assertThrows(IllegalArgumentException.class, () -> {

            accountRepository.save(bankAccount2);
        });
    }

    @Test
    void shouldFindAccountByAccountNumber() {

        // Arrange
        Customer customer = new Customer(1, "Test");
        BankAccount bankAccount = new BankAccount(12223, "Checking", customer);

        AccountRepository accountRepository = new AccountRepository();
        accountRepository.save(bankAccount);
        // Act

        BankAccount test = accountRepository.findByAccountNumber(12223);

        assertSame(bankAccount, test);


    }
    @Test
    void shouldReturnNullWhenAccountNotFound() {

        // Arrange
        Customer customer = new Customer(1, "Test");
        BankAccount bankAccount = new BankAccount(12224, "Checking", customer);

        AccountRepository accountRepository = new AccountRepository();
        accountRepository.save(bankAccount);
        // Act

        BankAccount test = accountRepository.findByAccountNumber(1222);

        // Assert
        assertNull(test);
    }


    @Test
    void shouldAllocateUniqueAccountNumbers() {

        // Arrange
        AccountRepository accountRepository = new AccountRepository();

        // Act
        int firstNumber = accountRepository.allocateAccountNumber();
        int secondNumber = accountRepository.allocateAccountNumber();
        int thirdNumber = accountRepository.allocateAccountNumber();

        // Write the second and third allocations

        // Assert
        assertEquals(1001, firstNumber);
        assertEquals(1002, secondNumber);
        assertEquals(1003, thirdNumber);



    }
}
