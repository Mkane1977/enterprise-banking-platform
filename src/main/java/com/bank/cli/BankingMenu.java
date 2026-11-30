package com.bank.cli;

import com.bank.model.BankAccount;
import com.bank.model.Customer;
import com.bank.service.AccountService;
import java.util.Scanner;




public class BankingMenu {

    private final AccountService accountService;
    private final Scanner scanner;
    public BankingMenu(AccountService accountService, Scanner scanner) {
        this.accountService = accountService;
        this.scanner = scanner;



    }

    public void displayMenu() {
        int choice = 0;
        String name;
        int id = 1;
        int accountNumber;


        do {
            System.out.println("===== BANKING APPLICATION =====");
            System.out.println("1. Open Checking Account");
            System.out.println("2. Find Account");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid choice, please enter a number.");
                scanner.nextLine();
                continue;

            }
            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1: System.out.print("Enter Customer Name: ");
                        name = scanner.nextLine();
                        if(name.isBlank()) {
                            System.out.println("Name cannot be blank");
                        continue;
                    }

                   Customer customer = new Customer(id,name);
                   id++;
                    BankAccount account = accountService.openAccount(customer);
                   System.out.println("Account Number: " + account.getAccountNumber());
                   System.out.println("Balance: " + account.getBalance());
                   System.out.println("Name: " + account.getOwner().getName());
                   System.out.println("Account Type: " + account.getAccountType());
                   System.out.println("CustomerID: " + customer.getCustomerId());
                   System.out.println(" ");
                   break;


                    case 2:
                        System.out.print("Enter Account Number: ");

                        if (!scanner.hasNextInt()) {
                            System.out.println("Invalid account number, please enter a number.");
                            System.out.println(" ");
                            scanner.nextLine();
                            continue;
                        }

                    accountNumber = scanner.nextInt();

                    BankAccount bankAccount = accountService.findAccount(accountNumber);

                    if(bankAccount == null) {
                        System.out.println("Account Not Found");
                        System.out.println(" ");
                        continue;

                    }
                    System.out.println("Account Number: " + bankAccount.getAccountNumber());
                    System.out.println("Balance: " + bankAccount.getBalance());
                    System.out.println("Name: " + bankAccount.getOwner().getName());
                    System.out.println("Account Type: " + bankAccount.getAccountType());
                    System.out.println(" ");
                    break;



                case 3: break;
                default: System.out.println("Invalid choice");

            }
        }
        while (choice != 3);
    }
}