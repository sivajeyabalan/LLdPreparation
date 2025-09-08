package com.invoice.repository;

import com.invoice.models.Customer;
import com.invoice.models.Product;
import com.invoice.models.Invoice;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class InvoiceRepository {
    private Map<String, Customer> customers;
    private Map<String, Product> products;
    private Map<String, Invoice> invoices;
    
    public InvoiceRepository() {
        this.customers = new ConcurrentHashMap<>();
        this.products = new ConcurrentHashMap<>();
        this.invoices = new ConcurrentHashMap<>();
    }
    
    public boolean saveCustomer(Customer customer) {
        try {
            customers.put(customer.getCustomerId(), customer);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers.values());
    }
    
    public Optional<Customer> findCustomerByEmail(String email) {
        return customers.values().stream()
                .filter(customer -> customer.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }
    
    public boolean saveProduct(Product product) {
        try {
            products.put(product.getProductId(), product);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }
    
    public Optional<Product> findProductByName(String name) {
        return products.values().stream()
                .filter(product -> product.getName().equalsIgnoreCase(name))
                .findFirst();
    }
    
    public boolean saveInvoice(Invoice invoice) {
        try {
            invoices.put(invoice.getInvoiceId(), invoice);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public Optional<Invoice> findInvoiceById(String invoiceId) {
        return Optional.ofNullable(invoices.get(invoiceId));
    }
    
    public List<Invoice> getAllInvoices() {
        return new ArrayList<>(invoices.values());
    }
    
    public boolean updateInvoice(Invoice invoice) {
        if (invoices.containsKey(invoice.getInvoiceId())) {
            invoices.put(invoice.getInvoiceId(), invoice);
            return true;
        }
        return false;
    }
    
    public boolean deleteInvoice(String invoiceId) {
        Invoice invoice = invoices.remove(invoiceId);
        return invoice != null;
    }
    
    public List<Invoice> getInvoicesByCustomer(String customerEmail) {
        return invoices.values().stream()
                .filter(invoice -> invoice.getCustomer().getEmail().equalsIgnoreCase(customerEmail))
                .collect(Collectors.toList());
    }
}
