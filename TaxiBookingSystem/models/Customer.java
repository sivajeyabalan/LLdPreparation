package com.taxi.models;

public class Customer {
    private String customerId;
    private String name;
    private String phone;
    private String email;
    private String address;
    private double rating;
    private int totalRides;
    
    public Customer(String name, String phone) {
        this.customerId = generateCustomerId();
        this.name = name;
        this.phone = phone;
        this.rating = 5.0;
        this.totalRides = 0;
    }
    
    private String generateCustomerId() {
        return "CUST" + System.currentTimeMillis();
    }
    
    // Getters and Setters
    public String getCustomerId() {
        return customerId;
    }
    
    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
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
    
    public void completeRide() {
        this.totalRides++;
    }
    
    public void updateRating(double newRating) {
        this.rating = (this.rating * totalRides + newRating) / (totalRides + 1);
    }
    
    @Override
    public String toString() {
        return "Customer{" +
                "customerId='" + customerId + '\'' +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", rating=" + rating +
                '}';
    }
}
