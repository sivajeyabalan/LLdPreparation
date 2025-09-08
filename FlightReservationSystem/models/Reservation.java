package com.flight.models;

import java.time.LocalDateTime;

public class Reservation {
    private String reservationId;
    private String flightNumber;
    private Passenger passenger;
    private String seatNumber;
    private String departure;
    private String arrival;
    private double fare;
    private LocalDateTime bookingTime;
    private String status; // CONFIRMED, CANCELLED, CHECKED_IN
    private boolean checkedIn;
    
    public Reservation(String reservationId, String flightNumber, Passenger passenger, String seatNumber, String departure, String arrival, double fare) {
        this.reservationId = reservationId;
        this.flightNumber = flightNumber;
        this.passenger = passenger;
        this.seatNumber = seatNumber;
        this.departure = departure;
        this.arrival = arrival;
        this.fare = fare;
        this.bookingTime = LocalDateTime.now();
        this.status = "CONFIRMED";
        this.checkedIn = false;
    }
    
    // Getters and Setters
    public String getReservationId() {
        return reservationId;
    }
    
    public void setReservationId(String reservationId) {
        this.reservationId = reservationId;
    }
    
    public String getFlightNumber() {
        return flightNumber;
    }
    
    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }
    
    public Passenger getPassenger() {
        return passenger;
    }
    
    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }
    
    public String getSeatNumber() {
        return seatNumber;
    }
    
    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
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
    
    public boolean isCheckedIn() {
        return checkedIn;
    }
    
    public void setCheckedIn(boolean checkedIn) {
        this.checkedIn = checkedIn;
    }
    
    public void cancel() {
        this.status = "CANCELLED";
    }
    
    public void checkIn() {
        this.checkedIn = true;
        this.status = "CHECKED_IN";
    }
    
    public boolean isCancelled() {
        return "CANCELLED".equals(status);
    }
    
    public boolean isConfirmed() {
        return "CONFIRMED".equals(status);
    }
    
    @Override
    public String toString() {
        return "Reservation{" +
                "reservationId='" + reservationId + '\'' +
                ", flightNumber='" + flightNumber + '\'' +
                ", passenger=" + passenger.getName() +
                ", seatNumber='" + seatNumber + '\'' +
                ", departure='" + departure + '\'' +
                ", arrival='" + arrival + '\'' +
                ", fare=" + fare +
                ", status='" + status + '\'' +
                ", checkedIn=" + checkedIn +
                '}';
    }
}
