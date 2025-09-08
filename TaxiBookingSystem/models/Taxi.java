package com.taxi.models;

public class Taxi {
    private String taxiId;
    private String taxiNumber;
    private String driverName;
    private String driverPhone;
    private String taxiType;
    private String currentLocation;
    private boolean isAvailable;
    private double rating;
    private int totalRides;
    
    public Taxi(String taxiNumber, String driverName, String taxiType) {
        this.taxiId = generateTaxiId();
        this.taxiNumber = taxiNumber;
        this.driverName = driverName;
        this.taxiType = taxiType;
        this.isAvailable = true;
        this.rating = 5.0;
        this.totalRides = 0;
    }
    
    private String generateTaxiId() {
        return "TAXI" + System.currentTimeMillis();
    }
    
    // Getters and Setters
    public String getTaxiId() {
        return taxiId;
    }
    
    public void setTaxiId(String taxiId) {
        this.taxiId = taxiId;
    }
    
    public String getTaxiNumber() {
        return taxiNumber;
    }
    
    public void setTaxiNumber(String taxiNumber) {
        this.taxiNumber = taxiNumber;
    }
    
    public String getDriverName() {
        return driverName;
    }
    
    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }
    
    public String getDriverPhone() {
        return driverPhone;
    }
    
    public void setDriverPhone(String driverPhone) {
        this.driverPhone = driverPhone;
    }
    
    public String getTaxiType() {
        return taxiType;
    }
    
    public void setTaxiType(String taxiType) {
        this.taxiType = taxiType;
    }
    
    public String getCurrentLocation() {
        return currentLocation;
    }
    
    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
    }
    
    public boolean isAvailable() {
        return isAvailable;
    }
    
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    
    public double getRating() {
        return rating;
    }
    
    public void setRating(double rating) {
        this.rating = rating;
    }
    
    public int getTotalRides() {
        return totalRides;
    }
    
    public void setTotalRides(int totalRides) {
        this.totalRides = totalRides;
    }
    
    public void book() {
        this.isAvailable = false;
    }
    
    public void completeRide() {
        this.isAvailable = true;
        this.totalRides++;
    }
    
    public void updateRating(double newRating) {
        this.rating = (this.rating * totalRides + newRating) / (totalRides + 1);
    }
    
    @Override
    public String toString() {
        return "Taxi{" +
                "taxiId='" + taxiId + '\'' +
                ", taxiNumber='" + taxiNumber + '\'' +
                ", driverName='" + driverName + '\'' +
                ", taxiType='" + taxiType + '\'' +
                ", isAvailable=" + isAvailable +
                ", rating=" + rating +
                '}';
    }
}
