package com.toll.models;

import java.time.LocalDateTime;

public class Payment {
    private String paymentId;
    private String vehicleNumber;
    private String tollBoothId;
    private double amount;
    private String paymentMethod; // CASH, CARD, UPI
    private LocalDateTime timestamp;
    private String status; // SUCCESS, FAILED, PENDING
    
    public Payment(String paymentId, String vehicleNumber, String tollBoothId, double amount, String paymentMethod) {
        this.paymentId = paymentId;
        this.vehicleNumber = vehicleNumber;
        this.tollBoothId = tollBoothId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.timestamp = LocalDateTime.now();
        this.status = "SUCCESS";
    }
    
    // Getters and Setters
    public String getPaymentId() {
        return paymentId;
    }
    
    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }
    
    public String getVehicleNumber() {
        return vehicleNumber;
    }
    
    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }
    
    public String getTollBoothId() {
        return tollBoothId;
    }
    
    public void setTollBoothId(String tollBoothId) {
        this.tollBoothId = tollBoothId;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public void setAmount(double amount) {
        this.amount = amount;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }
    
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public void markAsSuccess() {
        this.status = "SUCCESS";
    }
    
    public void markAsFailed() {
        this.status = "FAILED";
    }
    
    public boolean isSuccessful() {
        return "SUCCESS".equals(status);
    }
    
    @Override
    public String toString() {
        return "Payment{" +
                "paymentId='" + paymentId + '\'' +
                ", vehicleNumber='" + vehicleNumber + '\'' +
                ", tollBoothId='" + tollBoothId + '\'' +
                ", amount=" + amount +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
