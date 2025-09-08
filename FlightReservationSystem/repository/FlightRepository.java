package com.flight.repository;

import com.flight.models.Flight;
import com.flight.models.Reservation;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class FlightRepository {
    private Map<String, Flight> flights;
    private Map<String, Reservation> reservations;
    
    public FlightRepository() {
        this.flights = new ConcurrentHashMap<>();
        this.reservations = new ConcurrentHashMap<>();
        initializeFlights();
    }
    
    private void initializeFlights() {
        // Initialize with some sample flights
        Flight flight1 = new Flight("FL001", "Air India", "Mumbai", "Delhi", "08:00", "10:00");
        Flight flight2 = new Flight("FL002", "IndiGo", "Delhi", "Bangalore", "14:30", "17:00");
        Flight flight3 = new Flight("FL003", "SpiceJet", "Chennai", "Hyderabad", "06:00", "07:30");
        
        flights.put(flight1.getFlightNumber(), flight1);
        flights.put(flight2.getFlightNumber(), flight2);
        flights.put(flight3.getFlightNumber(), flight3);
    }
    
    public boolean saveFlight(Flight flight) {
        try {
            flights.put(flight.getFlightNumber(), flight);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public Optional<Flight> findFlightByNumber(String flightNumber) {
        return Optional.ofNullable(flights.get(flightNumber));
    }
    
    public List<Flight> getAllFlights() {
        return new ArrayList<>(flights.values());
    }
    
    public List<Flight> findFlightsByRoute(String departure, String arrival) {
        return flights.values().stream()
                .filter(flight -> flight.getDeparture().equalsIgnoreCase(departure) && 
                               flight.getArrival().equalsIgnoreCase(arrival))
                .collect(Collectors.toList());
    }
    
    public boolean saveReservation(Reservation reservation) {
        try {
            reservations.put(reservation.getReservationId(), reservation);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public Optional<Reservation> findReservationById(String reservationId) {
        return Optional.ofNullable(reservations.get(reservationId));
    }
    
    public List<Reservation> getAllReservations() {
        return new ArrayList<>(reservations.values());
    }
    
    public boolean updateReservation(Reservation reservation) {
        if (reservations.containsKey(reservation.getReservationId())) {
            reservations.put(reservation.getReservationId(), reservation);
            return true;
        }
        return false;
    }
}
