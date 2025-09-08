package com.taxi;

import com.taxi.services.TaxiService;
import com.taxi.models.Taxi;
import com.taxi.models.Customer;
import com.taxi.models.Booking;
import java.util.Scanner;

public class Main {
    private static TaxiService taxiService = new TaxiService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Taxi Booking System ===");
        
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    bookTaxi();
                    break;
                case 2:
                    cancelBooking();
                    break;
                case 3:
                    viewBooking();
                    break;
                case 4:
                    viewAvailableTaxis();
                    break;
                case 5:
                    addTaxi();
                    break;
                case 6:
                    completeRide();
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
        System.out.println("\n1. Book Taxi");
        System.out.println("2. Cancel Booking");
        System.out.println("3. View Booking");
        System.out.println("4. View Available Taxis");
        System.out.println("5. Add Taxi");
        System.out.println("6. Complete Ride");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static void bookTaxi() {
        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();
        System.out.print("Enter customer phone: ");
        String phone = scanner.nextLine();
        System.out.print("Enter pickup location: ");
        String pickupLocation = scanner.nextLine();
        System.out.print("Enter destination: ");
        String destination = scanner.nextLine();
        
        Customer customer = new Customer(name, phone);
        Booking booking = taxiService.bookTaxi(customer, pickupLocation, destination);
        
        if (booking != null) {
            System.out.println("Taxi booked successfully! Booking ID: " + booking.getBookingId());
        } else {
            System.out.println("No available taxis at the moment.");
        }
    }
    
    private static void cancelBooking() {
        System.out.print("Enter booking ID: ");
        String bookingId = scanner.nextLine();
        
        boolean success = taxiService.cancelBooking(bookingId);
        if (success) {
            System.out.println("Booking cancelled successfully!");
        } else {
            System.out.println("Booking not found.");
        }
    }
    
    private static void viewBooking() {
        System.out.print("Enter booking ID: ");
        String bookingId = scanner.nextLine();
        
        Booking booking = taxiService.getBooking(bookingId);
        if (booking != null) {
            System.out.println(booking);
        } else {
            System.out.println("Booking not found.");
        }
    }
    
    private static void viewAvailableTaxis() {
        System.out.println("Available Taxis:");
        taxiService.getAvailableTaxis().forEach(System.out::println);
    }
    
    private static void addTaxi() {
        System.out.print("Enter taxi number: ");
        String taxiNumber = scanner.nextLine();
        System.out.print("Enter driver name: ");
        String driverName = scanner.nextLine();
        System.out.print("Enter taxi type (SEDAN/SUV/HATCHBACK): ");
        String taxiType = scanner.nextLine();
        
        Taxi taxi = new Taxi(taxiNumber, driverName, taxiType);
        boolean success = taxiService.addTaxi(taxi);
        
        if (success) {
            System.out.println("Taxi added successfully!");
        } else {
            System.out.println("Failed to add taxi.");
        }
    }
    
    private static void completeRide() {
        System.out.print("Enter booking ID: ");
        String bookingId = scanner.nextLine();
        
        boolean success = taxiService.completeRide(bookingId);
        if (success) {
            System.out.println("Ride completed successfully!");
        } else {
            System.out.println("Booking not found.");
        }
    }
}
