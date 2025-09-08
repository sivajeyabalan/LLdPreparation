package com.elevator.models;

public class Passenger {
    private String name;
    private int currentFloor;
    private int destinationFloor;
    private boolean inElevator;
    private String elevatorId;
    
    public Passenger(String name, int currentFloor) {
        this.name = name;
        this.currentFloor = currentFloor;
        this.destinationFloor = -1;
        this.inElevator = false;
    }
    
    // Getters and Setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getCurrentFloor() {
        return currentFloor;
    }
    
    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
    }
    
    public int getDestinationFloor() {
        return destinationFloor;
    }
    
    public void setDestinationFloor(int destinationFloor) {
        this.destinationFloor = destinationFloor;
    }
    
    public boolean isInElevator() {
        return inElevator;
    }
    
    public void setInElevator(boolean inElevator) {
        this.inElevator = inElevator;
    }
    
    public String getElevatorId() {
        return elevatorId;
    }
    
    public void setElevatorId(String elevatorId) {
        this.elevatorId = elevatorId;
    }
    
    public void enterElevator(String elevatorId) {
        this.inElevator = true;
        this.elevatorId = elevatorId;
    }
    
    public void exitElevator() {
        this.inElevator = false;
        this.elevatorId = null;
        this.currentFloor = this.destinationFloor;
        this.destinationFloor = -1;
    }
    
    @Override
    public String toString() {
        return "Passenger{" +
                "name='" + name + '\'' +
                ", currentFloor=" + currentFloor +
                ", destinationFloor=" + destinationFloor +
                ", inElevator=" + inElevator +
                '}';
    }
}
