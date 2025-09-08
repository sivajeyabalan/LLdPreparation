package com.bus.models;

import java.util.ArrayList;
import java.util.List;

public class Bus {
    private String busNumber;
    private String busName;
    private String source;
    private String destination;
    private String departureTime;
    private String arrivalTime;
    private int totalSeats;
    private int availableSeats;
    private double fare;
    private List<String> occupiedSeats;
    
    public Bus(String busNumber, String busName, String source, String destination, String departureTime, int totalSeats) {
        this.busNumber = busNumber;
        this.busName = busName;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.fare = 50.0; // Default fare
        this.occupiedSeats = new ArrayList<>();
    }
    
    // Getters and Setters
    public String getBusNumber() {
        return busNumber;
    }
    
    public void setBusNumber(String busNumber) {
        this.busNumber = busNumber;
    }
    
    public String getBusName() {
        return busName;
    }
    
    public void setBusName(String busName) {
        this.busName = busName;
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
    
    public String getDepartureTime() {
        return departureTime;
    }
    
    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }
    
    public String getArrivalTime() {
        return arrivalTime;
    }
    
    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }
    
    public int getTotalSeats() {
        return totalSeats;
    }
    
    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }
    
    public int getAvailableSeats() {
        return availableSeats;
    }
    
    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
    
    public double getFare() {
        return fare;
    }
    
    public void setFare(double fare) {
        this.fare = fare;
    }
    
    public List<String> getOccupiedSeats() {
        return occupiedSeats;
    }
    
    public void setOccupiedSeats(List<String> occupiedSeats) {
        this.occupiedSeats = occupiedSeats;
    }
    
    public boolean bookSeat(int seatNumber) {
        String seat = String.valueOf(seatNumber);
        if (!occupiedSeats.contains(seat) && availableSeats > 0) {
            occupiedSeats.add(seat);
            availableSeats--;
            return true;
        }
        return false;
    }
    
    public boolean cancelSeat(int seatNumber) {
        String seat = String.valueOf(seatNumber);
        if (occupiedSeats.contains(seat)) {
            occupiedSeats.remove(seat);
            availableSeats++;
            return true;
        }
        return false;
    }
    
    public boolean isSeatAvailable(int seatNumber) {
        return !occupiedSeats.contains(String.valueOf(seatNumber));
    }
    
    @Override
    public String toString() {
        return "Bus{" +
                "busNumber='" + busNumber + '\'' +
                ", busName='" + busName + '\'' +
                ", source='" + source + '\'' +
                ", destination='" + destination + '\'' +
                ", departureTime='" + departureTime + '\'' +
                ", availableSeats=" + availableSeats +
                ", fare=" + fare +
                '}';
    }
}
