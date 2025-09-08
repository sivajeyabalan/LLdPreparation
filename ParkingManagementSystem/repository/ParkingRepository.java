package com.parking.repository;

import com.parking.models.ParkingSpot;
import com.parking.models.Vehicle;
import java.util.*;
import java.util.stream.Collectors;

public class ParkingRepository {
    private List<ParkingSpot> parkingSpots;
    private Map<String, ParkingSpot> vehicleToSpotMap;
    
    public ParkingRepository() {
        this.parkingSpots = new ArrayList<>();
        this.vehicleToSpotMap = new HashMap<>();
        initializeParkingSpots();
    }
    
    private void initializeParkingSpots() {
        // Initialize with some sample parking spots
        for (int i = 1; i <= 50; i++) {
            String spotType = i <= 30 ? "CAR" : (i <= 45 ? "BIKE" : "TRUCK");
            parkingSpots.add(new ParkingSpot(i, spotType));
        }
    }
    
    public Optional<ParkingSpot> findAvailableSpot(String vehicleType) {
        return parkingSpots.stream()
                .filter(spot -> !spot.isOccupied() && spot.getSpotType().equals(vehicleType))
                .findFirst();
    }
    
    public Optional<ParkingSpot> findSpotByVehicleNumber(String vehicleNumber) {
        return parkingSpots.stream()
                .filter(spot -> spot.isOccupied() && 
                        spot.getParkedVehicle().getVehicleNumber().equals(vehicleNumber))
                .findFirst();
    }
    
    public void updateSpot(ParkingSpot spot) {
        // In a real application, this would update the database
        int index = parkingSpots.indexOf(spot);
        if (index != -1) {
            parkingSpots.set(index, spot);
        }
    }
    
    public int getAvailableSpotsCount() {
        return (int) parkingSpots.stream().filter(spot -> !spot.isOccupied()).count();
    }
    
    public List<Vehicle> getAllParkedVehicles() {
        return parkingSpots.stream()
                .filter(ParkingSpot::isOccupied)
                .map(ParkingSpot::getParkedVehicle)
                .collect(Collectors.toList());
    }
    
    public List<ParkingSpot> getAllSpots() {
        return new ArrayList<>(parkingSpots);
    }
}
