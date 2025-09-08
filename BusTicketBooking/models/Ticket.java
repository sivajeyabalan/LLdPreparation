package com.bus.models;

import java.time.LocalDateTime;

public class Ticket {
    private String ticketId;
    private String busNumber;
    private Passenger passenger;
    private int seatNumber;
    private String source;
    private String destination;
    private double fare;
    private LocalDateTime bookingTime;
    private String status; // CONFIRMED, CANCELLED
    
    public Ticket(String ticketId, String busNumber, Passenger passenger, int seatNumber, String source, String destination, double fare) {
        this.ticketId = ticketId;
        this.busNumber = busNumber;
        this.passenger = passenger;
        this.seatNumber = seatNumber;
        this.source = source;
        this.destination = destination;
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
    
    public String getBusNumber() {
        return busNumber;
    }
    
    public void setBusNumber(String busNumber) {
        this.busNumber = busNumber;
    }
    
    public Passenger getPassenger() {
        return passenger;
    }
    
    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }
    
    public int getSeatNumber() {
        return seatNumber;
    }
    
    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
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
                ", busNumber='" + busNumber + '\'' +
                ", passenger=" + passenger.getName() +
                ", seatNumber=" + seatNumber +
                ", source='" + source + '\'' +
                ", destination='" + destination + '\'' +
                ", fare=" + fare +
                ", status='" + status + '\'' +
                '}';
    }
}
