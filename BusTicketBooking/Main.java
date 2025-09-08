package com.bus;

import com.bus.services.BusService;
import com.bus.models.Bus;
import com.bus.models.Passenger;
import com.bus.models.Ticket;
import java.util.Scanner;

public class Main {
    private static BusService busService = new BusService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Bus Ticket Booking System ===");
        
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    searchBuses();
                    break;
                case 2:
                    bookTicket();
                    break;
                case 3:
                    cancelTicket();
                    break;
                case 4:
                    viewTicket();
                    break;
                case 5:
                    viewAllBuses();
                    break;
                case 6:
                    addBus();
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
        System.out.println("\n1. Search Buses");
        System.out.println("2. Book Ticket");
        System.out.println("3. Cancel Ticket");
        System.out.println("4. View Ticket");
        System.out.println("5. View All Buses");
        System.out.println("6. Add Bus");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static void searchBuses() {
        System.out.print("Enter source city: ");
        String source = scanner.nextLine();
        System.out.print("Enter destination city: ");
        String destination = scanner.nextLine();
        System.out.print("Enter travel date (YYYY-MM-DD): ");
        String date = scanner.nextLine();
        
        System.out.println("Available buses:");
        busService.searchBuses(source, destination, date).forEach(System.out::println);
    }
    
    private static void bookTicket() {
        System.out.print("Enter bus number: ");
        String busNumber = scanner.nextLine();
        System.out.print("Enter passenger name: ");
        String name = scanner.nextLine();
        System.out.print("Enter passenger age: ");
        int age = scanner.nextInt();
        System.out.print("Enter seat number: ");
        int seatNumber = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        Passenger passenger = new Passenger(name, age);
        Ticket ticket = busService.bookTicket(busNumber, passenger, seatNumber);
        
        if (ticket != null) {
            System.out.println("Ticket booked successfully! Ticket ID: " + ticket.getTicketId());
        } else {
            System.out.println("Failed to book ticket.");
        }
    }
    
    private static void cancelTicket() {
        System.out.print("Enter ticket ID: ");
        String ticketId = scanner.nextLine();
        
        boolean success = busService.cancelTicket(ticketId);
        if (success) {
            System.out.println("Ticket cancelled successfully!");
        } else {
            System.out.println("Failed to cancel ticket.");
        }
    }
    
    private static void viewTicket() {
        System.out.print("Enter ticket ID: ");
        String ticketId = scanner.nextLine();
        
        Ticket ticket = busService.getTicket(ticketId);
        if (ticket != null) {
            System.out.println(ticket);
        } else {
            System.out.println("Ticket not found.");
        }
    }
    
    private static void viewAllBuses() {
        System.out.println("All Buses:");
        busService.getAllBuses().forEach(System.out::println);
    }
    
    private static void addBus() {
        System.out.print("Enter bus number: ");
        String busNumber = scanner.nextLine();
        System.out.print("Enter bus name: ");
        String busName = scanner.nextLine();
        System.out.print("Enter source: ");
        String source = scanner.nextLine();
        System.out.print("Enter destination: ");
        String destination = scanner.nextLine();
        System.out.print("Enter departure time: ");
        String departureTime = scanner.nextLine();
        System.out.print("Enter total seats: ");
        int totalSeats = scanner.nextInt();
        
        Bus bus = new Bus(busNumber, busName, source, destination, departureTime, totalSeats);
        boolean success = busService.addBus(bus);
        
        if (success) {
            System.out.println("Bus added successfully!");
        } else {
            System.out.println("Failed to add bus.");
        }
    }
}
