package com.bank.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CustomerTest {

    @Test
    void shouldCreateCustomerWithValidName() {

        // Arrange and Act
        Customer customer = new Customer(1, "Test");

        // Assert
        assertEquals("Test", customer.getName());

    }

    @Test
    void shouldRejectEmptyCustomerName() {


        //Customer customer = new Customer(1, "");

        assertThrows(IllegalArgumentException.class, () -> {
            new Customer(1, "");
            // Put the operation that should throw here
        });

    }

    @Test
    void shouldRejectWhitespaceCustomerName() {


        assertThrows(IllegalArgumentException.class, () -> {

            new Customer(1, "    ");

        });
    }
    @Test
   void  shouldRejectNullCustomerName(){

        assertThrows(IllegalArgumentException.class, () -> {
            new Customer(1, null);
        });
   }
}