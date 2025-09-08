package com.toll.services;

import com.toll.models.Vehicle;
import com.toll.models.TollBooth;
import com.toll.models.Payment;
import com.toll.repository.TollRepository;
import java.util.List;
import java.util.Optional;

public class TollService {
    private TollRepository tollRepository;
    
    public TollService() {
        this.tollRepository = new TollRepository();
    }
    
    public Payment processPayment(String vehicleNumber, String tollBoothId, String paymentMethod) {
        Optional<Vehicle> vehicle = tollRepository.findVehicleByNumber(vehicleNumber);
        Optional<TollBooth> tollBooth = tollRepository.findTollBoothById(tollBoothId);
        
        if (vehicle.isPresent() && tollBooth.isPresent()) {
            double amount = vehicle.get().getTollRate();
            String paymentId = generatePaymentId();
            Payment payment = new Payment(paymentId, vehicleNumber, tollBoothId, amount, paymentMethod);
            
            if (tollRepository.savePayment(payment)) {
                tollBooth.get().addTransaction(amount);
                return payment;
            }
        }
        
        return null;
    }
    
    public boolean addVehicle(Vehicle vehicle) {
        return tollRepository.saveVehicle(vehicle);
    }
    
    public boolean addTollBooth(TollBooth tollBooth) {
        return tollRepository.saveTollBooth(tollBooth);
    }
    
    public List<Payment> getAllPayments() {
        return tollRepository.getAllPayments();
    }
    
    public List<Vehicle> getAllVehicles() {
        return tollRepository.getAllVehicles();
    }
    
    public List<TollBooth> getAllTollBooths() {
        return tollRepository.getAllTollBooths();
    }
    
    public double getTotalRevenue() {
        return tollRepository.getTotalRevenue();
    }
    
    public int getTotalTransactions() {
        return tollRepository.getTotalTransactions();
    }
    
    public double getAveragePayment() {
        return tollRepository.getAveragePayment();
    }
    
    private String generatePaymentId() {
        return "PAY" + System.currentTimeMillis();
    }
}
