package com.bank.services;

import com.bank.models.Account;
import com.bank.models.Customer;
import com.bank.models.Transaction;
import com.bank.repository.BankRepository;
import java.util.List;
import java.util.Optional;

public class BankService {
    private BankRepository bankRepository;
    
    public BankService() {
        this.bankRepository = new BankRepository();
    }
    
    public Account createAccount(Customer customer, String accountType, double initialBalance) {
        String accountNumber = generateAccountNumber();
        Account account = new Account(accountNumber, customer, accountType, initialBalance);
        
        if (bankRepository.saveAccount(account)) {
            return account;
        }
        return null;
    }
    
    public boolean deposit(String accountNumber, double amount) {
        Optional<Account> account = bankRepository.findAccountByNumber(accountNumber);
        if (account.isPresent()) {
            return account.get().deposit(amount);
        }
        return false;
    }
    
    public boolean withdraw(String accountNumber, double amount) {
        Optional<Account> account = bankRepository.findAccountByNumber(accountNumber);
        if (account.isPresent()) {
            return account.get().withdraw(amount);
        }
        return false;
    }
    
    public Double getBalance(String accountNumber) {
        Optional<Account> account = bankRepository.findAccountByNumber(accountNumber);
        return account.map(Account::getBalance).orElse(null);
    }
    
    public boolean transfer(String fromAccountNumber, String toAccountNumber, double amount) {
        Optional<Account> fromAccount = bankRepository.findAccountByNumber(fromAccountNumber);
        Optional<Account> toAccount = bankRepository.findAccountByNumber(toAccountNumber);
        
        if (fromAccount.isPresent() && toAccount.isPresent()) {
            if (fromAccount.get().withdraw(amount)) {
                toAccount.get().deposit(amount);
                return true;
            }
        }
        return false;
    }
    
    public Account getAccount(String accountNumber) {
        return bankRepository.findAccountByNumber(accountNumber).orElse(null);
    }
    
    public List<Transaction> getTransactionHistory(String accountNumber) {
        Optional<Account> account = bankRepository.findAccountByNumber(accountNumber);
        return account.map(Account::getTransactions).orElse(null);
    }
    
    private String generateAccountNumber() {
        return "ACC" + System.currentTimeMillis();
    }
}
