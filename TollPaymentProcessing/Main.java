package com.toll;

import com.toll.services.TollService;
import com.toll.models.Vehicle;
import com.toll.models.TollBooth;
import com.toll.models.Payment;
import java.util.Scanner;

public class Main {
    private static TollService tollService = new TollService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Toll Payment Processing System ===");
        
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    processPayment();
                    break;
                case 2:
                    addVehicle();
                    break;
                case 3:
                    addTollBooth();
                    break;
                case 4:
                    viewPayments();
                    break;
                case 5:
                    viewVehicles();
                    break;
                case 6:
                    viewTollBooths();
                    break;
                case 7:
                    generateReport();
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
        System.out.println("\n1. Process Payment");
        System.out.println("2. Add Vehicle");
        System.out.println("3. Add Toll Booth");
        System.out.println("4. View Payments");
        System.out.println("5. View Vehicles");
        System.out.println("6. View Toll Booths");
        System.out.println("7. Generate Report");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static void processPayment() {
        System.out.print("Enter vehicle number: ");
        String vehicleNumber = scanner.nextLine();
        System.out.print("Enter toll booth ID: ");
        String tollBoothId = scanner.nextLine();
        System.out.print("Enter payment method (CASH/CARD/UPI): ");
        String paymentMethod = scanner.nextLine();
        
        Payment payment = tollService.processPayment(vehicleNumber, tollBoothId, paymentMethod);
        if (payment != null) {
            System.out.println("Payment processed successfully! Payment ID: " + payment.getPaymentId());
            System.out.println("Amount: $" + payment.getAmount());
        } else {
            System.out.println("Failed to process payment.");
        }
    }
    
    private static void addVehicle() {
        System.out.print("Enter vehicle number: ");
        String vehicleNumber = scanner.nextLine();
        System.out.print("Enter vehicle type (CAR/TRUCK/BUS): ");
        String vehicleType = scanner.nextLine();
        System.out.print("Enter owner name: ");
        String ownerName = scanner.nextLine();
        
        Vehicle vehicle = new Vehicle(vehicleNumber, vehicleType, ownerName);
        boolean success = tollService.addVehicle(vehicle);
        
        if (success) {
            System.out.println("Vehicle added successfully!");
        } else {
            System.out.println("Failed to add vehicle.");
        }
    }
    
    private static void addTollBooth() {
        System.out.print("Enter toll booth ID: ");
        String tollBoothId = scanner.nextLine();
        System.out.print("Enter location: ");
        String location = scanner.nextLine();
        System.out.print("Enter highway name: ");
        String highwayName = scanner.nextLine();
        
        TollBooth tollBooth = new TollBooth(tollBoothId, location, highwayName);
        boolean success = tollService.addTollBooth(tollBooth);
        
        if (success) {
            System.out.println("Toll booth added successfully!");
        } else {
            System.out.println("Failed to add toll booth.");
        }
    }
    
    private static void viewPayments() {
        System.out.println("All Payments:");
        tollService.getAllPayments().forEach(System.out::println);
    }
    
    private static void viewVehicles() {
        System.out.println("All Vehicles:");
        tollService.getAllVehicles().forEach(System.out::println);
    }
    
    private static void viewTollBooths() {
        System.out.println("All Toll Booths:");
        tollService.getAllTollBooths().forEach(System.out::println);
    }
    
    private static void generateReport() {
        System.out.println("Toll Payment Report:");
        System.out.println("Total Revenue: $" + tollService.getTotalRevenue());
        System.out.println("Total Transactions: " + tollService.getTotalTransactions());
        System.out.println("Average Payment: $" + tollService.getAveragePayment());
    }
}
