package com.surya.banksystem;

import java.util.Scanner;

public class BankSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Customer customer = new Customer("Surya", "admin", "1234");
        LoginService login = new LoginService(customer);
        Account account = new Account();
        LoanService loan = new LoanService();

        System.out.println("=== LOGIN SYSTEM ===");
        System.out.print("Enter Username: ");
        String u = sc.next();
        System.out.print("Enter Password: ");
        String p = sc.next();

        if(!login.login(u, p)) {
            System.out.println("System Exit");
            return;
        }

        int choice;

        do {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Apply Loan");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    System.out.print("Amount: ");
                    account.deposit(sc.nextDouble());
                    break;

                case 2:
                    System.out.print("Amount: ");
                    account.withdraw(sc.nextDouble());
                    break;

                case 3:
                    account.checkBalance();
                    break;

                case 4:
                    System.out.print("Enter salary: ");
                    loan.applyLoan(sc.nextDouble());
                    break;

                case 5:
                    System.out.println("Thank you");
                    break;
            }

        } while(choice != 5);
    }
}