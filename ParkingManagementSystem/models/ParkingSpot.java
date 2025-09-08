package com.parking.models;

public class ParkingSpot {
    private int spotId;
    private String spotType;
    private boolean isOccupied;
    private Vehicle parkedVehicle;
    
    public ParkingSpot(int spotId, String spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
        this.isOccupied = false;
    }
    
    // Getters and Setters
    public int getSpotId() {
        return spotId;
    }
    
    public void setSpotId(int spotId) {
        this.spotId = spotId;
    }
    
    public String getSpotType() {
        return spotType;
    }
    
    public void setSpotType(String spotType) {
        this.spotType = spotType;
    }
    
    public boolean isOccupied() {
        return isOccupied;
    }
    
    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }
    
    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }
    
    public void setParkedVehicle(Vehicle parkedVehicle) {
        this.parkedVehicle = parkedVehicle;
    }
    
    public void parkVehicle(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
        this.isOccupied = true;
    }
    
    public void removeVehicle() {
        this.parkedVehicle = null;
        this.isOccupied = false;
    }
    
    @Override
    public String toString() {
        return "ParkingSpot{" +
                "spotId=" + spotId +
                ", spotType='" + spotType + '\'' +
                ", isOccupied=" + isOccupied +
                '}';
    }
}
