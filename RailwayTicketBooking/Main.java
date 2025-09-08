package com.railway;

import com.railway.services.RailwayService;
import com.railway.models.Train;
import com.railway.models.Passenger;
import com.railway.models.Ticket;
import java.util.Scanner;

public class Main {
    private static RailwayService railwayService = new RailwayService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Railway Ticket Booking System ===");
        
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    searchTrains();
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
                    viewAllTrains();
                    break;
                case 6:
                    addTrain();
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
        System.out.println("\n1. Search Trains");
        System.out.println("2. Book Ticket");
        System.out.println("3. Cancel Ticket");
        System.out.println("4. View Ticket");
        System.out.println("5. View All Trains");
        System.out.println("6. Add Train");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static void searchTrains() {
        System.out.print("Enter source station: ");
        String source = scanner.nextLine();
        System.out.print("Enter destination station: ");
        String destination = scanner.nextLine();
        
        System.out.println("Available trains:");
        railwayService.searchTrains(source, destination).forEach(System.out::println);
    }
    
    private static void bookTicket() {
        System.out.print("Enter train number: ");
        String trainNumber = scanner.nextLine();
        System.out.print("Enter passenger name: ");
        String name = scanner.nextLine();
        System.out.print("Enter passenger age: ");
        int age = scanner.nextInt();
        System.out.print("Enter class (AC/SLEEPER/GENERAL): ");
        String className = scanner.nextLine();
        scanner.nextLine(); // consume newline
        
        Passenger passenger = new Passenger(name, age);
        Ticket ticket = railwayService.bookTicket(trainNumber, passenger, className);
        
        if (ticket != null) {
            System.out.println("Ticket booked successfully! Ticket ID: " + ticket.getTicketId());
        } else {
            System.out.println("Failed to book ticket.");
        }
    }
    
    private static void cancelTicket() {
        System.out.print("Enter ticket ID: ");
        String ticketId = scanner.nextLine();
        
        boolean success = railwayService.cancelTicket(ticketId);
        if (success) {
            System.out.println("Ticket cancelled successfully!");
        } else {
            System.out.println("Failed to cancel ticket.");
        }
    }
    
    private static void viewTicket() {
        System.out.print("Enter ticket ID: ");
        String ticketId = scanner.nextLine();
        
        Ticket ticket = railwayService.getTicket(ticketId);
        if (ticket != null) {
            System.out.println(ticket);
        } else {
            System.out.println("Ticket not found.");
        }
    }
    
    private static void viewAllTrains() {
        System.out.println("All Trains:");
        railwayService.getAllTrains().forEach(System.out::println);
    }
    
    private static void addTrain() {
        System.out.print("Enter train number: ");
        String trainNumber = scanner.nextLine();
        System.out.print("Enter train name: ");
        String trainName = scanner.nextLine();
        System.out.print("Enter source: ");
        String source = scanner.nextLine();
        System.out.print("Enter destination: ");
        String destination = scanner.nextLine();
        System.out.print("Enter departure time: ");
        String departureTime = scanner.nextLine();
        
        Train train = new Train(trainNumber, trainName, source, destination, departureTime);
        boolean success = railwayService.addTrain(train);
        
        if (success) {
            System.out.println("Train added successfully!");
        } else {
            System.out.println("Failed to add train.");
        }
    }
}
