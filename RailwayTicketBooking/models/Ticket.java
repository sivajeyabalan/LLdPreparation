package com.railway.models;

import java.time.LocalDateTime;

public class Ticket {
    private String ticketId;
    private String trainNumber;
    private Passenger passenger;
    private String source;
    private String destination;
    private String className;
    private double fare;
    private LocalDateTime bookingTime;
    private String status; // CONFIRMED, CANCELLED, WAITING
    
    public Ticket(String ticketId, String trainNumber, Passenger passenger, String source, String destination, String className, double fare) {
        this.ticketId = ticketId;
        this.trainNumber = trainNumber;
        this.passenger = passenger;
        this.source = source;
        this.destination = destination;
        this.className = className;
        this.fare = fare;
        this.bookingTime = LocalDateTime.now();
        this.status = "CONFIRMED";
    }
    
    // Getters and Setters
    public String getTicketId() {
        return ticketId;
    }
    
    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }
    
    public String getTrainNumber() {
        return trainNumber;
    }
    
    public void setTrainNumber(String trainNumber) {
        this.trainNumber = trainNumber;
    }
    
    public Passenger getPassenger() {
        return passenger;
    }
    
    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }
    
    public String getSource() {
        return source;
    }
    
    public void setSource(String source) {
        this.source = source;
    }
    
    public String getDestination() {
        return destination;
    }
    
    public void setDestination(String destination) {
        this.destination = destination;
    }
    
    public String getClassName() {
        return className;
    }
    
    public void setClassName(String className) {
        this.className = className;
    }
    
    public double getFare() {
        return fare;
    }
    
    public void setFare(double fare) {
        this.fare = fare;
    }
    
    public LocalDateTime getBookingTime() {
        return bookingTime;
    }
    
    public void setBookingTime(LocalDateTime bookingTime) {
        this.bookingTime = bookingTime;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public void cancel() {
        this.status = "CANCELLED";
    }
    
    public boolean isCancelled() {
        return "CANCELLED".equals(status);
    }
    
    public boolean isConfirmed() {
        return "CONFIRMED".equals(status);
    }
    
    @Override
    public String toString() {
        return "Ticket{" +
                "ticketId='" + ticketId + '\'' +
                ", trainNumber='" + trainNumber + '\'' +
                ", passenger=" + passenger.getName() +
                ", source='" + source + '\'' +
                ", destination='" + destination + '\'' +
                ", className='" + className + '\'' +
                ", fare=" + fare +
                ", status='" + status + '\'' +
                '}';
    }
}
