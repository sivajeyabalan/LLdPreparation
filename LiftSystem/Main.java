package com.lift;

import com.lift.services.LiftService;
import com.lift.models.Lift;
import com.lift.models.Passenger;
import java.util.Scanner;

public class Main {
    private static LiftService liftService = new LiftService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Lift System ===");
        
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    callLift();
                    break;
                case 2:
                    enterLift();
                    break;
                case 3:
                    selectFloor();
                    break;
                case 4:
                    exitLift();
                    break;
                case 5:
                    viewLiftStatus();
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
        System.out.println("\n1. Call Lift");
        System.out.println("2. Enter Lift");
        System.out.println("3. Select Floor");
        System.out.println("4. Exit Lift");
        System.out.println("5. View Lift Status");
        System.out.println("6. View Passengers");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static void callLift() {
        System.out.print("Enter your current floor: ");
        int currentFloor = scanner.nextInt();
        System.out.print("Enter destination floor: ");
        int destinationFloor = scanner.nextInt();
        
        boolean success = liftService.callLift(currentFloor, destinationFloor);
        if (success) {
            System.out.println("Lift called successfully!");
        } else {
            System.out.println("Failed to call lift.");
        }
    }
    
    private static void enterLift() {
        System.out.print("Enter passenger name: ");
        String name = scanner.nextLine();
        System.out.print("Enter current floor: ");
        int currentFloor = scanner.nextInt();
        
        Passenger passenger = new Passenger(name, currentFloor);
        boolean success = liftService.enterLift(passenger);
        
        if (success) {
            System.out.println("Passenger entered lift successfully!");
        } else {
            System.out.println("Failed to enter lift.");
        }
    }
    
    private static void selectFloor() {
        System.out.print("Enter passenger name: ");
        String passengerName = scanner.nextLine();
        System.out.print("Enter destination floor: ");
        int destinationFloor = scanner.nextInt();
        
        boolean success = liftService.selectFloor(passengerName, destinationFloor);
        if (success) {
            System.out.println("Floor selected successfully!");
        } else {
            System.out.println("Failed to select floor.");
        }
    }
    
    private static void exitLift() {
        System.out.print("Enter passenger name: ");
        String passengerName = scanner.nextLine();
        
        boolean success = liftService.exitLift(passengerName);
        if (success) {
            System.out.println("Passenger exited lift successfully!");
        } else {
            System.out.println("Failed to exit lift.");
        }
    }
    
    private static void viewLiftStatus() {
        System.out.println("Lift Status:");
        liftService.getAllLifts().forEach(System.out::println);
    }
    
    private static void viewPassengers() {
        System.out.println("Passengers in lifts:");
        liftService.getAllPassengers().forEach(System.out::println);
    }
}
