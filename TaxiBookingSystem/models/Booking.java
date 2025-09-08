package com.taxi.models;

import java.time.LocalDateTime;

public class Booking {
    private String bookingId;
    private Customer customer;
    private Taxi taxi;
    private String pickupLocation;
    private String destination;
    private LocalDateTime bookingTime;
    private LocalDateTime pickupTime;
    private LocalDateTime dropTime;
    private double fare;
    private String status; // PENDING, CONFIRMED, IN_PROGRESS, COMPLETED, CANCELLED
    
    public Booking(String bookingId, Customer customer, Taxi taxi, String pickupLocation, String destination, double fare) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.taxi = taxi;
        this.pickupLocation = pickupLocation;
        this.destination = destination;
        this.bookingTime = LocalDateTime.now();
        this.fare = fare;
        this.status = "PENDING";
    }
    
    // Getters and Setters
    public String getBookingId() {
        return bookingId;
    }
    
    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }
    
    public Customer getCustomer() {
        return customer;
    }
    
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    
    public Taxi getTaxi() {
        return taxi;
    }
    
    public void setTaxi(Taxi taxi) {
        this.taxi = taxi;
    }
    
    public String getPickupLocation() {
        return pickupLocation;
    }
    
    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }
    
    public String getDestination() {
        return destination;
    }
    
    public void setDestination(String destination) {
        this.destination = destination;
    }
    
    public LocalDateTime getBookingTime() {
        return bookingTime;
    }
    
    public void setBookingTime(LocalDateTime bookingTime) {
        this.bookingTime = bookingTime;
    }
    
    public LocalDateTime getPickupTime() {
        return pickupTime;
    }
    
    public void setPickupTime(LocalDateTime pickupTime) {
        this.pickupTime = pickupTime;
    }
    
    public LocalDateTime getDropTime() {
        return dropTime;
    }
    
    public void setDropTime(LocalDateTime dropTime) {
        this.dropTime = dropTime;
    }
    
    public double getFare() {
        return fare;
    }
    
    public void setFare(double fare) {
        this.fare = fare;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public void confirm() {
        this.status = "CONFIRMED";
        this.taxi.book();
    }
    
    public void startRide() {
        this.status = "IN_PROGRESS";
        this.pickupTime = LocalDateTime.now();
    }
    
    public void completeRide() {
        this.status = "COMPLETED";
        this.dropTime = LocalDateTime.now();
        this.taxi.completeRide();
        this.customer.completeRide();
    }
    
    public void cancel() {
        this.status = "CANCELLED";
        this.taxi.setAvailable(true);
    }
    
    public boolean isCompleted() {
        return "COMPLETED".equals(status);
    }
    
    public boolean isCancelled() {
        return "CANCELLED".equals(status);
    }
    
    @Override
    public String toString() {
        return "Booking{" +
                "bookingId='" + bookingId + '\'' +
                ", customer=" + customer.getName() +
                ", taxi=" + taxi.getTaxiNumber() +
                ", pickupLocation='" + pickupLocation + '\'' +
                ", destination='" + destination + '\'' +
                ", fare=" + fare +
                ", status='" + status + '\'' +
                '}';
    }
}
