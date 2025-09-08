package com.taxi.repository;

import com.taxi.models.Taxi;
import com.taxi.models.Customer;
import com.taxi.models.Booking;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class TaxiRepository {
    private Map<String, Taxi> taxis;
    private Map<String, Customer> customers;
    private Map<String, Booking> bookings;
    
    public TaxiRepository() {
        this.taxis = new ConcurrentHashMap<>();
        this.customers = new ConcurrentHashMap<>();
        this.bookings = new ConcurrentHashMap<>();
        initializeTaxis();
    }
    
    private void initializeTaxis() {
        // Initialize with some sample taxis
        Taxi taxi1 = new Taxi("TN01", "John Doe", "SEDAN");
        Taxi taxi2 = new Taxi("TN02", "Jane Smith", "SUV");
        Taxi taxi3 = new Taxi("TN03", "Bob Johnson", "HATCHBACK");
        
        taxis.put(taxi1.getTaxiId(), taxi1);
        taxis.put(taxi2.getTaxiId(), taxi2);
        taxis.put(taxi3.getTaxiId(), taxi3);
    }
    
    public boolean saveTaxi(Taxi taxi) {
        try {
            taxis.put(taxi.getTaxiId(), taxi);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public Optional<Taxi> findTaxiById(String taxiId) {
        return Optional.ofNullable(taxis.get(taxiId));
    }
    
    public List<Taxi> getAllTaxis() {
        return new ArrayList<>(taxis.values());
    }
    
    public List<Taxi> getAvailableTaxis() {
        return taxis.values().stream()
                .filter(Taxi::isAvailable)
                .collect(Collectors.toList());
    }
    
    public Optional<Taxi> findAvailableTaxi() {
        return taxis.values().stream()
                .filter(Taxi::isAvailable)
                .findFirst();
    }
    
    public boolean saveCustomer(Customer customer) {
        try {
            customers.put(customer.getCustomerId(), customer);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public Optional<Customer> findCustomerById(String customerId) {
        return Optional.ofNullable(customers.get(customerId));
    }
    
    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers.values());
    }
    
    public boolean saveBooking(Booking booking) {
        try {
            bookings.put(booking.getBookingId(), booking);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public Optional<Booking> findBookingById(String bookingId) {
        return Optional.ofNullable(bookings.get(bookingId));
    }
    
    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings.values());
    }
    
    public List<Booking> getBookingsByCustomer(String customerId) {
        return bookings.values().stream()
                .filter(booking -> booking.getCustomer().getCustomerId().equals(customerId))
                .collect(Collectors.toList());
    }
    
    public boolean updateBooking(Booking booking) {
        if (bookings.containsKey(booking.getBookingId())) {
            bookings.put(booking.getBookingId(), booking);
            return true;
        }
        return false;
    }
}
