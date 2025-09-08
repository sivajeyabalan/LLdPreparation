package com.bank.repository;

import com.bank.models.Account;
import com.bank.models.Customer;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class BankRepository {
    private Map<String, Account> accounts;
    private Map<String, Customer> customers;
    
    public BankRepository() {
        this.accounts = new ConcurrentHashMap<>();
        this.customers = new ConcurrentHashMap<>();
    }
    
    public boolean saveAccount(Account account) {
        try {
            accounts.put(account.getAccountNumber(), account);
            customers.put(account.getCustomer().getCustomerId(), account.getCustomer());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public Optional<Account> findAccountByNumber(String accountNumber) {
        return Optional.ofNullable(accounts.get(accountNumber));
    }
    
    public Optional<Customer> findCustomerById(String customerId) {
        return Optional.ofNullable(customers.get(customerId));
    }
    
    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts.values());
    }
    
    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers.values());
    }
    
    public boolean deleteAccount(String accountNumber) {
        Account account = accounts.remove(accountNumber);
        return account != null;
    }
    
    public List<Account> getAccountsByCustomer(String customerId) {
        return accounts.values().stream()
                .filter(account -> account.getCustomer().getCustomerId().equals(customerId))
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    public boolean updateAccount(Account account) {
        if (accounts.containsKey(account.getAccountNumber())) {
            accounts.put(account.getAccountNumber(), account);
            return true;
        }
        return false;
    }
}
