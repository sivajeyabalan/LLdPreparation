package com.invoice;

import com.invoice.services.InvoiceService;
import com.invoice.models.Invoice;
import com.invoice.models.Customer;
import com.invoice.models.Product;
import java.util.Scanner;

public class Main {
    private static InvoiceService invoiceService = new InvoiceService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Invoice Management System ===");
        
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    createInvoice();
                    break;
                case 2:
                    addCustomer();
                    break;
                case 3:
                    addProduct();
                    break;
                case 4:
                    viewInvoice();
                    break;
                case 5:
                    viewAllInvoices();
                    break;
                case 6:
                    updateInvoice();
                    break;
                case 7:
                    deleteInvoice();
                    break;
                case 8:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n1. Create Invoice");
        System.out.println("2. Add Customer");
        System.out.println("3. Add Product");
        System.out.println("4. View Invoice");
        System.out.println("5. View All Invoices");
        System.out.println("6. Update Invoice");
        System.out.println("7. Delete Invoice");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static void createInvoice() {
        System.out.print("Enter customer email: ");
        String customerEmail = scanner.nextLine();
        System.out.print("Enter product name: ");
        String productName = scanner.nextLine();
        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        Invoice invoice = invoiceService.createInvoice(customerEmail, productName, quantity);
        if (invoice != null) {
            System.out.println("Invoice created successfully! Invoice ID: " + invoice.getInvoiceId());
        } else {
            System.out.println("Failed to create invoice.");
        }
    }
    
    private static void addCustomer() {
        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();
        System.out.print("Enter address: ");
        String address = scanner.nextLine();
        
        Customer customer = new Customer(name, email, phone, address);
        boolean success = invoiceService.addCustomer(customer);
        
        if (success) {
            System.out.println("Customer added successfully!");
        } else {
            System.out.println("Failed to add customer.");
        }
    }
    
    private static void addProduct() {
        System.out.print("Enter product name: ");
        String name = scanner.nextLine();
        System.out.print("Enter description: ");
        String description = scanner.nextLine();
        System.out.print("Enter price: ");
        double price = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        
        Product product = new Product(name, description, price);
        boolean success = invoiceService.addProduct(product);
        
        if (success) {
            System.out.println("Product added successfully!");
        } else {
            System.out.println("Failed to add product.");
        }
    }
    
    private static void viewInvoice() {
        System.out.print("Enter invoice ID: ");
        String invoiceId = scanner.nextLine();
        
        Invoice invoice = invoiceService.getInvoice(invoiceId);
        if (invoice != null) {
            System.out.println(invoice);
        } else {
            System.out.println("Invoice not found.");
        }
    }
    
    private static void viewAllInvoices() {
        System.out.println("All Invoices:");
        invoiceService.getAllInvoices().forEach(System.out::println);
    }
    
    private static void updateInvoice() {
        System.out.print("Enter invoice ID: ");
        String invoiceId = scanner.nextLine();
        System.out.print("Enter new status (PENDING/PAID/CANCELLED): ");
        String status = scanner.nextLine();
        
        boolean success = invoiceService.updateInvoiceStatus(invoiceId, status);
        if (success) {
            System.out.println("Invoice updated successfully!");
        } else {
            System.out.println("Failed to update invoice.");
        }
    }
    
    private static void deleteInvoice() {
        System.out.print("Enter invoice ID to delete: ");
        String invoiceId = scanner.nextLine();
        
        boolean success = invoiceService.deleteInvoice(invoiceId);
        if (success) {
            System.out.println("Invoice deleted successfully!");
        } else {
            System.out.println("Failed to delete invoice.");
        }
    }
}
