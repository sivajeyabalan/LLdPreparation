package com.flight;

import com.flight.services.FlightService;
import com.flight.models.Flight;
import com.flight.models.Passenger;
import com.flight.models.Reservation;
import java.util.Scanner;

public class Main {
    private static FlightService flightService = new FlightService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Flight Reservation System ===");
        
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    searchFlights();
                    break;
                case 2:
                    makeReservation();
                    break;
                case 3:
                    cancelReservation();
                    break;
                case 4:
                    viewReservation();
                    break;
                case 5:
                    viewAllFlights();
                    break;
                case 6:
                    addFlight();
                    break;
                case 7:
                    checkIn();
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
        System.out.println("\n1. Search Flights");
        System.out.println("2. Make Reservation");
        System.out.println("3. Cancel Reservation");
        System.out.println("4. View Reservation");
        System.out.println("5. View All Flights");
        System.out.println("6. Add Flight");
        System.out.println("7. Check In");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static void searchFlights() {
        System.out.print("Enter departure city: ");
        String departure = scanner.nextLine();
        System.out.print("Enter arrival city: ");
        String arrival = scanner.nextLine();
        System.out.print("Enter departure date (YYYY-MM-DD): ");
        String date = scanner.nextLine();
        
        System.out.println("Available flights:");
        flightService.searchFlights(departure, arrival, date).forEach(System.out::println);
    }
    
    private static void makeReservation() {
        System.out.print("Enter flight number: ");
        String flightNumber = scanner.nextLine();
        System.out.print("Enter passenger name: ");
        String name = scanner.nextLine();
        System.out.print("Enter passenger age: ");
        int age = scanner.nextInt();
        System.out.print("Enter seat number: ");
        String seatNumber = scanner.nextLine();
        scanner.nextLine(); // consume newline
        
        Passenger passenger = new Passenger(name, age);
        Reservation reservation = flightService.makeReservation(flightNumber, passenger, seatNumber);
        
        if (reservation != null) {
            System.out.println("Reservation made successfully! Reservation ID: " + reservation.getReservationId());
        } else {
            System.out.println("Failed to make reservation.");
        }
    }
    
    private static void cancelReservation() {
        System.out.print("Enter reservation ID: ");
        String reservationId = scanner.nextLine();
        
        boolean success = flightService.cancelReservation(reservationId);
        if (success) {
            System.out.println("Reservation cancelled successfully!");
        } else {
            System.out.println("Failed to cancel reservation.");
        }
    }
    
    private static void viewReservation() {
        System.out.print("Enter reservation ID: ");
        String reservationId = scanner.nextLine();
        
        Reservation reservation = flightService.getReservation(reservationId);
        if (reservation != null) {
            System.out.println(reservation);
        } else {
            System.out.println("Reservation not found.");
        }
    }
    
    private static void viewAllFlights() {
        System.out.println("All Flights:");
        flightService.getAllFlights().forEach(System.out::println);
    }
    
    private static void addFlight() {
        System.out.print("Enter flight number: ");
        String flightNumber = scanner.nextLine();
        System.out.print("Enter airline: ");
        String airline = scanner.nextLine();
        System.out.print("Enter departure city: ");
        String departure = scanner.nextLine();
        System.out.print("Enter arrival city: ");
        String arrival = scanner.nextLine();
        System.out.print("Enter departure time: ");
        String departureTime = scanner.nextLine();
        System.out.print("Enter arrival time: ");
        String arrivalTime = scanner.nextLine();
        
        Flight flight = new Flight(flightNumber, airline, departure, arrival, departureTime, arrivalTime);
        boolean success = flightService.addFlight(flight);
        
        if (success) {
            System.out.println("Flight added successfully!");
        } else {
            System.out.println("Failed to add flight.");
        }
    }
    
    private static void checkIn() {
        System.out.print("Enter reservation ID: ");
        String reservationId = scanner.nextLine();
        
        boolean success = flightService.checkIn(reservationId);
        if (success) {
            System.out.println("Check-in successful!");
        } else {
            System.out.println("Check-in failed.");
        }
    }
}
