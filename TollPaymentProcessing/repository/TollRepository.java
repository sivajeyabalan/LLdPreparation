package com.toll.repository;

import com.toll.models.Vehicle;
import com.toll.models.TollBooth;
import com.toll.models.Payment;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class TollRepository {
    private Map<String, Vehicle> vehicles;
    private Map<String, TollBooth> tollBooths;
    private Map<String, Payment> payments;
    
    public TollRepository() {
        this.vehicles = new ConcurrentHashMap<>();
        this.tollBooths = new ConcurrentHashMap<>();
        this.payments = new ConcurrentHashMap<>();
        initializeTollBooths();
    }
    
    private void initializeTollBooths() {
        // Initialize with some sample toll booths
        TollBooth booth1 = new TollBooth("TB001", "Highway 1 - Exit 5", "Highway 1");
        TollBooth booth2 = new TollBooth("TB002", "Highway 2 - Exit 10", "Highway 2");
        TollBooth booth3 = new TollBooth("TB003", "Highway 3 - Exit 15", "Highway 3");
        
        tollBooths.put(booth1.getTollBoothId(), booth1);
        tollBooths.put(booth2.getTollBoothId(), booth2);
        tollBooths.put(booth3.getTollBoothId(), booth3);
    }
    
    public boolean saveVehicle(Vehicle vehicle) {
        try {
            vehicles.put(vehicle.getVehicleId(), vehicle);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public List<Vehicle> getAllVehicles() {
        return new ArrayList<>(vehicles.values());
    }
    
    public Optional<Vehicle> findVehicleByNumber(String vehicleNumber) {
        return vehicles.values().stream()
                .filter(vehicle -> vehicle.getVehicleNumber().equalsIgnoreCase(vehicleNumber))
                .findFirst();
    }
    
    public boolean saveTollBooth(TollBooth tollBooth) {
        try {
            tollBooths.put(tollBooth.getTollBoothId(), tollBooth);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public List<TollBooth> getAllTollBooths() {
        return new ArrayList<>(tollBooths.values());
    }
    
    public Optional<TollBooth> findTollBoothById(String tollBoothId) {
        return Optional.ofNullable(tollBooths.get(tollBoothId));
    }
    
    public boolean savePayment(Payment payment) {
        try {
            payments.put(payment.getPaymentId(), payment);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public List<Payment> getAllPayments() {
        return new ArrayList<>(payments.values());
    }
    
    public double getTotalRevenue() {
        return payments.values().stream()
                .filter(Payment::isSuccessful)
                .mapToDouble(Payment::getAmount)
                .sum();
    }
    
    public int getTotalTransactions() {
        return (int) payments.values().stream()
                .filter(Payment::isSuccessful)
                .count();
    }
    
    public double getAveragePayment() {
        List<Payment> successfulPayments = payments.values().stream()
                .filter(Payment::isSuccessful)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
        
        if (successfulPayments.isEmpty()) {
            return 0.0;
        }
        
        return successfulPayments.stream()
                .mapToDouble(Payment::getAmount)
                .average()
                .orElse(0.0);
    }
}
