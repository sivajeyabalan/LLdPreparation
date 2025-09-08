package com.toll.models;

public class TollBooth {
    private String tollBoothId;
    private String location;
    private String highwayName;
    private boolean isActive;
    private double totalRevenue;
    private int totalTransactions;
    
    public TollBooth(String tollBoothId, String location, String highwayName) {
        this.tollBoothId = tollBoothId;
        this.location = location;
        this.highwayName = highwayName;
        this.isActive = true;
        this.totalRevenue = 0.0;
        this.totalTransactions = 0;
    }
    
    // Getters and Setters
    public String getTollBoothId() {
        return tollBoothId;
    }
    
    public void setTollBoothId(String tollBoothId) {
        this.tollBoothId = tollBoothId;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public String getHighwayName() {
        return highwayName;
    }
    
    public void setHighwayName(String highwayName) {
        this.highwayName = highwayName;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean active) {
        isActive = active;
    }
    
    public double getTotalRevenue() {
        return totalRevenue;
    }
    
    public void setTotalRevenue(double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
    
    public int getTotalTransactions() {
        return totalTransactions;
    }
    
    public void setTotalTransactions(int totalTransactions) {
        this.totalTransactions = totalTransactions;
    }
    
    public void addTransaction(double amount) {
        this.totalRevenue += amount;
        this.totalTransactions++;
    }
    
    public void activate() {
        this.isActive = true;
    }
    
    public void deactivate() {
        this.isActive = false;
    }
    
    @Override
    public String toString() {
        return "TollBooth{" +
                "tollBoothId='" + tollBoothId + '\'' +
                ", location='" + location + '\'' +
                ", highwayName='" + highwayName + '\'' +
                ", isActive=" + isActive +
                ", totalRevenue=" + totalRevenue +
                '}';
    }
}
