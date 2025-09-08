package com.invoice.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private String invoiceId;
    private Customer customer;
    private List<InvoiceItem> items;
    private double subtotal;
    private double tax;
    private double total;
    private LocalDateTime createdDate;
    private String status; // PENDING, PAID, CANCELLED
    
    public Invoice(String invoiceId, Customer customer) {
        this.invoiceId = invoiceId;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.subtotal = 0.0;
        this.tax = 0.0;
        this.total = 0.0;
        this.createdDate = LocalDateTime.now();
        this.status = "PENDING";
    }
    
    // Getters and Setters
    public String getInvoiceId() {
        return invoiceId;
    }
    
    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }
    
    public Customer getCustomer() {
        return customer;
    }
    
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    
    public List<InvoiceItem> getItems() {
        return items;
    }
    
    public void setItems(List<InvoiceItem> items) {
        this.items = items;
    }
    
    public double getSubtotal() {
        return subtotal;
    }
    
    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
    
    public double getTax() {
        return tax;
    }
    
    public void setTax(double tax) {
        this.tax = tax;
    }
    
    public double getTotal() {
        return total;
    }
    
    public void setTotal(double total) {
        this.total = total;
    }
    
    public LocalDateTime getCreatedDate() {
        return createdDate;
    }
    
    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public void addItem(InvoiceItem item) {
        items.add(item);
        calculateTotals();
    }
    
    public void calculateTotals() {
        subtotal = items.stream().mapToDouble(InvoiceItem::getTotal).sum();
        tax = subtotal * 0.1; // 10% tax
        total = subtotal + tax;
    }
    
    public void markAsPaid() {
        this.status = "PAID";
    }
    
    public void cancel() {
        this.status = "CANCELLED";
    }
    
    public boolean isPaid() {
        return "PAID".equals(status);
    }
    
    public boolean isCancelled() {
        return "CANCELLED".equals(status);
    }
    
    @Override
    public String toString() {
        return "Invoice{" +
                "invoiceId='" + invoiceId + '\'' +
                ", customer=" + customer.getName() +
                ", total=" + total +
                ", status='" + status + '\'' +
                ", createdDate=" + createdDate +
                '}';
    }
    
    public static class InvoiceItem {
        private Product product;
        private int quantity;
        private double unitPrice;
        private double total;
        
        public InvoiceItem(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
            this.unitPrice = product.getPrice();
            this.total = unitPrice * quantity;
        }
        
        public Product getProduct() {
            return product;
        }
        
        public int getQuantity() {
            return quantity;
        }
        
        public double getUnitPrice() {
            return unitPrice;
        }
        
        public double getTotal() {
            return total;
        }
    }
}
