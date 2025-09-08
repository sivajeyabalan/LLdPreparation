package com.flight.services;

import com.flight.models.Flight;
import com.flight.models.Passenger;
import com.flight.models.Reservation;
import com.flight.repository.FlightRepository;
import java.util.List;
import java.util.Optional;

public class FlightService {
    private FlightRepository flightRepository;
    
    public FlightService() {
        this.flightRepository = new FlightRepository();
    }
    
    public List<Flight> searchFlights(String departure, String arrival, String date) {
        return flightRepository.findFlightsByRoute(departure, arrival);
    }
    
    public Reservation makeReservation(String flightNumber, Passenger passenger, String seatNumber) {
        Optional<Flight> flight = flightRepository.findFlightByNumber(flightNumber);
        
        if (flight.isPresent() && flight.get().bookSeat(seatNumber)) {
            String reservationId = generateReservationId();
            double fare = calculateFare(flight.get(), seatNumber);
            Reservation reservation = new Reservation(reservationId, flightNumber, passenger, seatNumber, 
                    flight.get().getDeparture(), flight.get().getArrival(), fare);
            
            if (flightRepository.saveReservation(reservation)) {
                return reservation;
            }
        }
        
        return null;
    }
    
    public boolean cancelReservation(String reservationId) {
        Optional<Reservation> reservation = flightRepository.findReservationById(reservationId);
        
        if (reservation.isPresent()) {
            Optional<Flight> flight = flightRepository.findFlightByNumber(reservation.get().getFlightNumber());
            if (flight.isPresent()) {
                flight.get().cancelSeat(reservation.get().getSeatNumber());
                reservation.get().cancel();
                return flightRepository.updateReservation(reservation.get());
            }
        }
        
        return false;
    }
    
    public Reservation getReservation(String reservationId) {
        return flightRepository.findReservationById(reservationId).orElse(null);
    }
    
    public List<Flight> getAllFlights() {
        return flightRepository.getAllFlights();
    }
    
    public boolean addFlight(Flight flight) {
        return flightRepository.saveFlight(flight);
    }
    
    public boolean checkIn(String reservationId) {
        Optional<Reservation> reservation = flightRepository.findReservationById(reservationId);
        
        if (reservation.isPresent()) {
            reservation.get().checkIn();
            return flightRepository.updateReservation(reservation.get());
        }
        
        return false;
    }
    
    private String generateReservationId() {
        return "RES" + System.currentTimeMillis();
    }
    
    private double calculateFare(Flight flight, String seatNumber) {
        double baseFare = flight.getBaseFare();
        
        // Business class seats (A, B, C rows)
        if (seatNumber.startsWith("A") || seatNumber.startsWith("B") || seatNumber.startsWith("C")) {
            return baseFare * 2.0;
        }
        // Economy class seats
        else {
            return baseFare;
        }
    }
}
