package com.taxi.services;

import com.taxi.models.Taxi;
import com.taxi.models.Customer;
import com.taxi.models.Booking;
import com.taxi.repository.TaxiRepository;
import java.util.List;
import java.util.Optional;

public class TaxiService {
    private TaxiRepository taxiRepository;
    
    public TaxiService() {
        this.taxiRepository = new TaxiRepository();
    }
    
    public Booking bookTaxi(Customer customer, String pickupLocation, String destination) {
        Optional<Taxi> availableTaxi = taxiRepository.findAvailableTaxi();
        
        if (availableTaxi.isPresent()) {
            String bookingId = generateBookingId();
            double fare = calculateFare(pickupLocation, destination, availableTaxi.get().getTaxiType());
            Booking booking = new Booking(bookingId, customer, availableTaxi.get(), pickupLocation, destination, fare);
            
            if (taxiRepository.saveBooking(booking)) {
                booking.confirm();
                return booking;
            }
        }
        
        return null;
    }
    
    public boolean cancelBooking(String bookingId) {
        Optional<Booking> booking = taxiRepository.findBookingById(bookingId);
        
        if (booking.isPresent()) {
            booking.get().cancel();
            return taxiRepository.updateBooking(booking.get());
        }
        
        return false;
    }
    
    public Booking getBooking(String bookingId) {
        return taxiRepository.findBookingById(bookingId).orElse(null);
    }
    
    public List<Taxi> getAvailableTaxis() {
        return taxiRepository.getAvailableTaxis();
    }
    
    public boolean addTaxi(Taxi taxi) {
        return taxiRepository.saveTaxi(taxi);
    }
    
    public boolean completeRide(String bookingId) {
        Optional<Booking> booking = taxiRepository.findBookingById(bookingId);
        
        if (booking.isPresent()) {
            booking.get().completeRide();
            return taxiRepository.updateBooking(booking.get());
        }
        
        return false;
    }
    
    public List<Booking> getBookingsByCustomer(String customerId) {
        return taxiRepository.getBookingsByCustomer(customerId);
    }
    
    public List<Taxi> getAllTaxis() {
        return taxiRepository.getAllTaxis();
    }
    
    private String generateBookingId() {
        return "BOOK" + System.currentTimeMillis();
    }
    
    private double calculateFare(String pickupLocation, String destination, String taxiType) {
        double baseFare = 50.0; // Base fare
        double distanceFare = 10.0; // Per km fare
        
        switch (taxiType.toUpperCase()) {
            case "SUV":
                return baseFare + (distanceFare * 1.5);
            case "SEDAN":
                return baseFare + distanceFare;
            case "HATCHBACK":
                return baseFare + (distanceFare * 0.8);
            default:
                return baseFare + distanceFare;
        }
    }
}
