package com.bank;

import com.bank.cli.BankingMenu;
import java.util.Scanner;

import com.bank.repository.AccountRepository;
import com.bank.service.AccountService;




public class Main {


    public static void main(String[] args) {


        AccountRepository accountRepository = new AccountRepository();
        AccountService accountService = new AccountService(accountRepository);


        Scanner scanner = new Scanner(System.in);
        BankingMenu bankingMenu = new BankingMenu(accountService, scanner);

        bankingMenu.displayMenu();


    }
}
