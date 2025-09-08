package com.parking;

import com.parking.services.ParkingService;
import com.parking.models.Vehicle;
import com.parking.models.ParkingSpot;
import java.util.Scanner;

public class Main {
    private static ParkingService parkingService = new ParkingService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Parking Management System ===");
        
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    parkVehicle();
                    break;
                case 2:
                    removeVehicle();
                    break;
                case 3:
                    viewAvailableSpots();
                    break;
                case 4:
                    viewParkedVehicles();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n1. Park Vehicle");
        System.out.println("2. Remove Vehicle");
        System.out.println("3. View Available Spots");
        System.out.println("4. View Parked Vehicles");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static void parkVehicle() {
        System.out.print("Enter vehicle number: ");
        String vehicleNumber = scanner.nextLine();
        System.out.print("Enter vehicle type (CAR/BIKE/TRUCK): ");
        String vehicleType = scanner.nextLine();
        
        Vehicle vehicle = new Vehicle(vehicleNumber, vehicleType);
        boolean success = parkingService.parkVehicle(vehicle);
        
        if (success) {
            System.out.println("Vehicle parked successfully!");
        } else {
            System.out.println("No available spots for this vehicle type.");
        }
    }
    
    private static void removeVehicle() {
        System.out.print("Enter vehicle number to remove: ");
        String vehicleNumber = scanner.nextLine();
        
        boolean success = parkingService.removeVehicle(vehicleNumber);
        if (success) {
            System.out.println("Vehicle removed successfully!");
        } else {
            System.out.println("Vehicle not found.");
        }
    }
    
    private static void viewAvailableSpots() {
        System.out.println("Available spots: " + parkingService.getAvailableSpots());
    }
    
    private static void viewParkedVehicles() {
        System.out.println("Parked vehicles:");
        parkingService.getParkedVehicles().forEach(System.out::println);
    }
}
