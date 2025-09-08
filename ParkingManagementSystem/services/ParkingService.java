package com.parking.services;

import com.parking.models.Vehicle;
import com.parking.models.ParkingSpot;
import com.parking.repository.ParkingRepository;
import java.util.List;
import java.util.Optional;

public class ParkingService {
    private ParkingRepository parkingRepository;
    
    public ParkingService() {
        this.parkingRepository = new ParkingRepository();
    }
    
    public boolean parkVehicle(Vehicle vehicle) {
        Optional<ParkingSpot> availableSpot = parkingRepository.findAvailableSpot(vehicle.getVehicleType());
        
        if (availableSpot.isPresent()) {
            availableSpot.get().parkVehicle(vehicle);
            parkingRepository.updateSpot(availableSpot.get());
            return true;
        }
        
        return false;
    }
    
    public boolean removeVehicle(String vehicleNumber) {
        Optional<ParkingSpot> spotWithVehicle = parkingRepository.findSpotByVehicleNumber(vehicleNumber);
        
        if (spotWithVehicle.isPresent()) {
            spotWithVehicle.get().removeVehicle();
            parkingRepository.updateSpot(spotWithVehicle.get());
            return true;
        }
        
        return false;
    }
    
    public int getAvailableSpots() {
        return parkingRepository.getAvailableSpotsCount();
    }
    
    public List<Vehicle> getParkedVehicles() {
        return parkingRepository.getAllParkedVehicles();
    }
    
    public double calculateParkingFee(String vehicleNumber) {
        // Implementation for calculating parking fee based on duration
        return 0.0;
    }
}
