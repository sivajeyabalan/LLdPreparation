package com.toll.models;

public class Vehicle {
    private String vehicleId;
    private String vehicleNumber;
    private String vehicleType;
    private String ownerName;
    private String ownerPhone;
    private String ownerEmail;
    
    public Vehicle(String vehicleNumber, String vehicleType, String ownerName) {
        this.vehicleId = generateVehicleId();
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.ownerName = ownerName;
    }
    
    private String generateVehicleId() {
        return "VEH" + System.currentTimeMillis();
    }
    
    // Getters and Setters
    public String getVehicleId() {
        return vehicleId;
    }
    
    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }
    
    public String getVehicleNumber() {
        return vehicleNumber;
    }
    
    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }
    
    public String getVehicleType() {
        return vehicleType;
    }
    
    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }
    
    public String getOwnerName() {
        return ownerName;
    }
    
    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
    
    public String getOwnerPhone() {
        return ownerPhone;
    }
    
    public void setOwnerPhone(String ownerPhone) {
        this.ownerPhone = ownerPhone;
    }
    
    public String getOwnerEmail() {
        return ownerEmail;
    }
    
    public void setOwnerEmail(String ownerEmail) {
        this.ownerEmail = ownerEmail;
    }
    
    public double getTollRate() {
        switch (vehicleType.toUpperCase()) {
            case "CAR":
                return 2.0;
            case "TRUCK":
                return 5.0;
            case "BUS":
                return 4.0;
            default:
                return 2.0;
        }
    }
    
    @Override
    public String toString() {
        return "Vehicle{" +
                "vehicleId='" + vehicleId + '\'' +
                ", vehicleNumber='" + vehicleNumber + '\'' +
                ", vehicleType='" + vehicleType + '\'' +
                ", ownerName='" + ownerName + '\'' +
                '}';
    }
}
