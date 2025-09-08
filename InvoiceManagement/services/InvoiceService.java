package com.invoice.services;

import com.invoice.models.Customer;
import com.invoice.models.Product;
import com.invoice.models.Invoice;
import com.invoice.repository.InvoiceRepository;
import java.util.List;
import java.util.Optional;

public class InvoiceService {
    private InvoiceRepository invoiceRepository;
    
    public InvoiceService() {
        this.invoiceRepository = new InvoiceRepository();
    }
    
    public Invoice createInvoice(String customerEmail, String productName, int quantity) {
        Optional<Customer> customer = invoiceRepository.findCustomerByEmail(customerEmail);
        Optional<Product> product = invoiceRepository.findProductByName(productName);
        
        if (customer.isPresent() && product.isPresent()) {
            String invoiceId = generateInvoiceId();
            Invoice invoice = new Invoice(invoiceId, customer.get());
            
            Invoice.InvoiceItem item = new Invoice.InvoiceItem(product.get(), quantity);
            invoice.addItem(item);
            
            if (invoiceRepository.saveInvoice(invoice)) {
                return invoice;
            }
        }
        
        return null;
    }
    
    public boolean addCustomer(Customer customer) {
        return invoiceRepository.saveCustomer(customer);
    }
    
    public boolean addProduct(Product product) {
        return invoiceRepository.saveProduct(product);
    }
    
    public Invoice getInvoice(String invoiceId) {
        return invoiceRepository.findInvoiceById(invoiceId).orElse(null);
    }
    
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.getAllInvoices();
    }
    
    public boolean updateInvoiceStatus(String invoiceId, String status) {
        Optional<Invoice> invoice = invoiceRepository.findInvoiceById(invoiceId);
        if (invoice.isPresent()) {
            invoice.get().setStatus(status);
            return invoiceRepository.updateInvoice(invoice.get());
        }
        return false;
    }
    
    public boolean deleteInvoice(String invoiceId) {
        return invoiceRepository.deleteInvoice(invoiceId);
    }
    
    public List<Customer> getAllCustomers() {
        return invoiceRepository.getAllCustomers();
    }
    
    public List<Product> getAllProducts() {
        return invoiceRepository.getAllProducts();
    }
    
    private String generateInvoiceId() {
        return "INV" + System.currentTimeMillis();
    }
}
