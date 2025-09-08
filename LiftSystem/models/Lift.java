package com.lift.models;

import java.util.ArrayList;
import java.util.List;

public class Lift {
    private String liftId;
    private int currentFloor;
    private int maxFloor;
    private int capacity;
    private boolean isMoving;
    private String direction; // UP, DOWN, IDLE
    private List<Passenger> passengers;
    private List<Integer> requestedFloors;
    
    public Lift(String liftId, int maxFloor, int capacity) {
        this.liftId = liftId;
        this.currentFloor = 0;
        this.maxFloor = maxFloor;
        this.capacity = capacity;
        this.isMoving = false;
        this.direction = "IDLE";
        this.passengers = new ArrayList<>();
        this.requestedFloors = new ArrayList<>();
    }
    
    // Getters and Setters
    public String getLiftId() {
        return liftId;
    }
    
    public void setLiftId(String liftId) {
        this.liftId = liftId;
    }
    
    public int getCurrentFloor() {
        return currentFloor;
    }
    
    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
    }
    
    public int getMaxFloor() {
        return maxFloor;
    }
    
    public void setMaxFloor(int maxFloor) {
        this.maxFloor = maxFloor;
    }
    
    public int getCapacity() {
        return capacity;
    }
    
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    
    public boolean isMoving() {
        return isMoving;
    }
    
    public void setMoving(boolean moving) {
        isMoving = moving;
    }
    
    public String getDirection() {
        return direction;
    }
    
    public void setDirection(String direction) {
        this.direction = direction;
    }
    
    public List<Passenger> getPassengers() {
        return passengers;
    }
    
    public void setPassengers(List<Passenger> passengers) {
        this.passengers = passengers;
    }
    
    public List<Integer> getRequestedFloors() {
        return requestedFloors;
    }
    
    public void setRequestedFloors(List<Integer> requestedFloors) {
        this.requestedFloors = requestedFloors;
    }
    
    public boolean addPassenger(Passenger passenger) {
        if (passengers.size() < capacity) {
            passengers.add(passenger);
            return true;
        }
        return false;
    }
    
    public boolean removePassenger(Passenger passenger) {
        return passengers.remove(passenger);
    }
    
    public void addFloorRequest(int floor) {
        if (!requestedFloors.contains(floor)) {
            requestedFloors.add(floor);
        }
    }
    
    public boolean isFull() {
        return passengers.size() >= capacity;
    }
    
    public void moveToFloor(int floor) {
        if (floor > currentFloor) {
            direction = "UP";
        } else if (floor < currentFloor) {
            direction = "DOWN";
        } else {
            direction = "IDLE";
        }
        currentFloor = floor;
        requestedFloors.remove(Integer.valueOf(floor));
    }
    
    @Override
    public String toString() {
        return "Lift{" +
                "liftId='" + liftId + '\'' +
                ", currentFloor=" + currentFloor +
                ", capacity=" + capacity +
                ", isMoving=" + isMoving +
                ", direction='" + direction + '\'' +
                ", passengerCount=" + passengers.size() +
                '}';
    }
}
