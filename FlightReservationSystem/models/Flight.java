package com.flight.models;

import java.util.ArrayList;
import java.util.List;

public class Flight {
    private String flightNumber;
    private String airline;
    private String departure;
    private String arrival;
    private String departureTime;
    private String arrivalTime;
    private int totalSeats;
    private int availableSeats;
    private double baseFare;
    private List<String> occupiedSeats;
    
    public Flight(String flightNumber, String airline, String departure, String arrival, String departureTime, String arrivalTime) {
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.departure = departure;
        this.arrival = arrival;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.totalSeats = 100; // Default capacity
        this.availableSeats = 100;
        this.baseFare = 200.0; // Default base fare
        this.occupiedSeats = new ArrayList<>();
    }
    
    // Getters and Setters
    public String getFlightNumber() {
        return flightNumber;
    }
    
    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }
    
    public String getAirline() {
        return airline;
    }
    
    public void setAirline(String airline) {
        this.airline = airline;
    }
    
    public String getDeparture() {
        return departure;
    }
    
    public void setDeparture(String departure) {
        this.departure = departure;
    }
    
    public String getArrival() {
        return arrival;
    }
    
    public void setArrival(String arrival) {
        this.arrival = arrival;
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
    
    public double getBaseFare() {
        return baseFare;
    }
    
    public void setBaseFare(double baseFare) {
        this.baseFare = baseFare;
    }
    
    public List<String> getOccupiedSeats() {
        return occupiedSeats;
    }
    
    public void setOccupiedSeats(List<String> occupiedSeats) {
        this.occupiedSeats = occupiedSeats;
    }
    
    public boolean bookSeat(String seatNumber) {
        if (!occupiedSeats.contains(seatNumber) && availableSeats > 0) {
            occupiedSeats.add(seatNumber);
            availableSeats--;
            return true;
        }
        return false;
    }
    
    public boolean cancelSeat(String seatNumber) {
        if (occupiedSeats.contains(seatNumber)) {
            occupiedSeats.remove(seatNumber);
            availableSeats++;
            return true;
        }
        return false;
    }
    
    public boolean isSeatAvailable(String seatNumber) {
        return !occupiedSeats.contains(seatNumber);
    }
    
    @Override
    public String toString() {
        return "Flight{" +
                "flightNumber='" + flightNumber + '\'' +
                ", airline='" + airline + '\'' +
                ", departure='" + departure + '\'' +
                ", arrival='" + arrival + '\'' +
                ", departureTime='" + departureTime + '\'' +
                ", availableSeats=" + availableSeats +
                '}';
    }
}
