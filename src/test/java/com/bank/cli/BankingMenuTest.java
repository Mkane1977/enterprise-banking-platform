package com.bank.cli;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import com.bank.repository.AccountRepository;
import com.bank.service.AccountService;
import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

public class BankingMenuTest {



    @Test
    void shouldExitWhenUserSelectsThree() {
        // Arrange
        AccountRepository accountRepository = new AccountRepository();
        AccountService accountService = new AccountService(accountRepository);
        Scanner scanner = new Scanner("3\n");
        BankingMenu bankingMenu = new BankingMenu(accountService,scanner);

        // Act / Assert
                assertDoesNotThrow(() -> bankingMenu.displayMenu());
    }

    @Test
    void shouldHandleNonNumericMenuInput(){
        AccountRepository accountRepository = new AccountRepository();
        AccountService accountService = new AccountService(accountRepository);
        Scanner scanner = new Scanner("abc\n3\n");
        BankingMenu bankingMenu = new BankingMenu(accountService,scanner);
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;


        try {
            System.setOut(new PrintStream(output));

            assertDoesNotThrow(() -> bankingMenu.displayMenu());

        } finally {
            System.setOut(originalOut);
        }
        String consoleOutput = output.toString();

        assertTrue(consoleOutput.contains(
                "Invalid choice, please enter a number."
        ));
       // assertDoesNotThrow(() -> bankingMenu.displayMenu());
    }




    @Test
    void shouldHandleNonNumericAccountNumber() {
        // Arrange
        AccountRepository accountRepository = new AccountRepository();
        AccountService accountService = new AccountService(accountRepository);
        Scanner scanner = new Scanner("2\nabc\n3\n");
        BankingMenu bankingMenu = new BankingMenu(accountService,scanner);
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));

            assertDoesNotThrow(() -> bankingMenu.displayMenu());

        } finally {
            System.setOut(originalOut);
        }
        String consoleOutput = output.toString();
        assertEquals(
                2,
                consoleOutput.split("===== BANKING APPLICATION =====", -1).length - 1
        );


        assertTrue(consoleOutput.contains(
                "Invalid account number, please enter a number."


        ));
        assertFalse(consoleOutput.contains(
                "Invalid choice, please enter a number."
        ));





        // Act / Assert
    }

    @Test
    void shouldHandleBlankCustomerName() {
        AccountRepository accountRepository = new AccountRepository();
        AccountService accountService = new AccountService(accountRepository);
        Scanner scanner = new Scanner("1\n\n3\n");
        BankingMenu bankingMenu = new BankingMenu(accountService,scanner);
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));

            assertDoesNotThrow(() -> bankingMenu.displayMenu());

        } finally {
            System.setOut(originalOut);
        }
        String consoleOutput = output.toString();

        assertTrue(consoleOutput.contains(
                "Name cannot be blank"
        ));


    }

    @Test
    void shouldRejectWhitespaceOnlyCustomerName() {



        AccountRepository accountRepository = new AccountRepository();
        AccountService accountService = new AccountService(accountRepository);
        Scanner scanner = new Scanner("1\n   \n3\n");
        BankingMenu bankingMenu = new BankingMenu(accountService,scanner);
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));

            assertDoesNotThrow(() -> bankingMenu.displayMenu());

        } finally {
            System.setOut(originalOut);
        }
        String consoleOutput = output.toString();

        assertTrue(consoleOutput.contains(
                "Name cannot be blank"
        ));


    }

}