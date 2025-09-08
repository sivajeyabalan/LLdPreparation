package com.bank;

import com.bank.services.BankService;
import com.bank.models.Account;
import com.bank.models.Customer;
import java.util.Scanner;

public class Main {
    private static BankService bankService = new BankService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Bank Management System ===");
        
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    transfer();
                    break;
                case 6:
                    viewAccountDetails();
                    break;
                case 7:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n1. Create Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Check Balance");
        System.out.println("5. Transfer Money");
        System.out.println("6. View Account Details");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static void createAccount() {
        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();
        System.out.print("Enter account type (SAVINGS/CURRENT): ");
        String accountType = scanner.nextLine();
        System.out.print("Enter initial balance: ");
        double initialBalance = scanner.nextDouble();
        
        Customer customer = new Customer(name, email, phone);
        Account account = bankService.createAccount(customer, accountType, initialBalance);
        
        if (account != null) {
            System.out.println("Account created successfully! Account Number: " + account.getAccountNumber());
        } else {
            System.out.println("Failed to create account.");
        }
    }
    
    private static void deposit() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();
        
        boolean success = bankService.deposit(accountNumber, amount);
        if (success) {
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Deposit failed. Account not found.");
        }
    }
    
    private static void withdraw() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();
        
        boolean success = bankService.withdraw(accountNumber, amount);
        if (success) {
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println("Withdrawal failed. Insufficient funds or account not found.");
        }
    }
    
    private static void checkBalance() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        Double balance = bankService.getBalance(accountNumber);
        if (balance != null) {
            System.out.println("Current balance: $" + balance);
        } else {
            System.out.println("Account not found.");
        }
    }
    
    private static void transfer() {
        System.out.print("Enter from account number: ");
        String fromAccount = scanner.nextLine();
        System.out.print("Enter to account number: ");
        String toAccount = scanner.nextLine();
        System.out.print("Enter amount to transfer: ");
        double amount = scanner.nextDouble();
        
        boolean success = bankService.transfer(fromAccount, toAccount, amount);
        if (success) {
            System.out.println("Transfer successful!");
        } else {
            System.out.println("Transfer failed. Check account numbers and balance.");
        }
    }
    
    private static void viewAccountDetails() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        Account account = bankService.getAccount(accountNumber);
        if (account != null) {
            System.out.println(account);
        } else {
            System.out.println("Account not found.");
        }
    }
}
