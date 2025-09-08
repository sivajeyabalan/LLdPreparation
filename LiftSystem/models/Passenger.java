package com.lift.models;

public class Passenger {
    private String name;
    private int currentFloor;
    private int destinationFloor;
    private boolean inLift;
    private String liftId;
    
    public Passenger(String name, int currentFloor) {
        this.name = name;
        this.currentFloor = currentFloor;
        this.destinationFloor = -1;
        this.inLift = false;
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
    
    public boolean isInLift() {
        return inLift;
    }
    
    public void setInLift(boolean inLift) {
        this.inLift = inLift;
    }
    
    public String getLiftId() {
        return liftId;
    }
    
    public void setLiftId(String liftId) {
        this.liftId = liftId;
    }
    
    public void enterLift(String liftId) {
        this.inLift = true;
        this.liftId = liftId;
    }
    
    public void exitLift() {
        this.inLift = false;
        this.liftId = null;
        this.currentFloor = this.destinationFloor;
        this.destinationFloor = -1;
    }
    
    @Override
    public String toString() {
        return "Passenger{" +
                "name='" + name + '\'' +
                ", currentFloor=" + currentFloor +
                ", destinationFloor=" + destinationFloor +
                ", inLift=" + inLift +
                '}';
    }
}
