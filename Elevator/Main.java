package com.elevator;

import com.elevator.services.ElevatorService;
import com.elevator.models.Elevator;
import com.elevator.models.Passenger;
import java.util.Scanner;

public class Main {
    private static ElevatorService elevatorService = new ElevatorService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Elevator System ===");
        
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    callElevator();
                    break;
                case 2:
                    enterElevator();
                    break;
                case 3:
                    selectFloor();
                    break;
                case 4:
                    exitElevator();
                    break;
                case 5:
                    viewElevatorStatus();
                    break;
                case 6:
                    viewPassengers();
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
        System.out.println("\n1. Call Elevator");
        System.out.println("2. Enter Elevator");
        System.out.println("3. Select Floor");
        System.out.println("4. Exit Elevator");
        System.out.println("5. View Elevator Status");
        System.out.println("6. View Passengers");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static void callElevator() {
        System.out.print("Enter your current floor: ");
        int currentFloor = scanner.nextInt();
        System.out.print("Enter destination floor: ");
        int destinationFloor = scanner.nextInt();
        
        boolean success = elevatorService.callElevator(currentFloor, destinationFloor);
        if (success) {
            System.out.println("Elevator called successfully!");
        } else {
            System.out.println("Failed to call elevator.");
        }
    }
    
    private static void enterElevator() {
        System.out.print("Enter passenger name: ");
        String name = scanner.nextLine();
        System.out.print("Enter current floor: ");
        int currentFloor = scanner.nextInt();
        
        Passenger passenger = new Passenger(name, currentFloor);
        boolean success = elevatorService.enterElevator(passenger);
        
        if (success) {
            System.out.println("Passenger entered elevator successfully!");
        } else {
            System.out.println("Failed to enter elevator.");
        }
    }
    
    private static void selectFloor() {
        System.out.print("Enter passenger name: ");
        String passengerName = scanner.nextLine();
        System.out.print("Enter destination floor: ");
        int destinationFloor = scanner.nextInt();
        
        boolean success = elevatorService.selectFloor(passengerName, destinationFloor);
        if (success) {
            System.out.println("Floor selected successfully!");
        } else {
            System.out.println("Failed to select floor.");
        }
    }
    
    private static void exitElevator() {
        System.out.print("Enter passenger name: ");
        String passengerName = scanner.nextLine();
        
        boolean success = elevatorService.exitElevator(passengerName);
        if (success) {
            System.out.println("Passenger exited elevator successfully!");
        } else {
            System.out.println("Failed to exit elevator.");
        }
    }
    
    private static void viewElevatorStatus() {
        System.out.println("Elevator Status:");
        elevatorService.getAllElevators().forEach(System.out::println);
    }
    
    private static void viewPassengers() {
        System.out.println("Passengers in elevators:");
        elevatorService.getAllPassengers().forEach(System.out::println);
    }
}
