package com.bank.model;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {

    @Test
    void shouldCreateAccountWithZeroBalance() {

        Customer customer = new Customer(1,"Test");
        // Arrange: Create a Customer

        // Act: Create a BankAccount
        BankAccount account = new BankAccount(33344,"Checking",customer);
        // Assert: Verify its balance

        BigDecimal balance = account.getBalance();
        assertEquals(BigDecimal.ZERO,balance);


    }

    @Test
    void shouldAssociateAccountWithCustomer() {

        Customer customer1 = new Customer(1, "John");
        BankAccount account = new BankAccount(33344,"Checking",customer1);
        assertSame(customer1,account.getOwner());
    }

    @Test
    void shouldRejectNullAccountOwner() {

        // Your implementation
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount(33344, "Checking", null);
        });
    }
}