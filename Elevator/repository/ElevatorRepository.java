package com.elevator.repository;

import com.elevator.models.Elevator;
import com.elevator.models.Passenger;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class ElevatorRepository {
    private Map<String, Elevator> elevators;
    private Map<String, Passenger> passengers;
    
    public ElevatorRepository() {
        this.elevators = new ConcurrentHashMap<>();
        this.passengers = new ConcurrentHashMap<>();
        initializeElevators();
    }
    
    private void initializeElevators() {
        // Initialize with 2 elevators
        elevators.put("ELEV1", new Elevator("ELEV1", 10, 8));
        elevators.put("ELEV2", new Elevator("ELEV2", 10, 8));
    }
    
    public Optional<Elevator> findAvailableElevator() {
        return elevators.values().stream()
                .filter(elevator -> !elevator.isFull())
                .findFirst();
    }
    
    public Optional<Elevator> findElevatorAtFloor(int floor) {
        return elevators.values().stream()
                .filter(elevator -> elevator.getCurrentFloor() == floor)
                .findFirst();
    }
    
    public Optional<Elevator> findElevatorById(String elevatorId) {
        return Optional.ofNullable(elevators.get(elevatorId));
    }
    
    public List<Elevator> getAllElevators() {
        return new ArrayList<>(elevators.values());
    }
    
    public boolean saveElevator(Elevator elevator) {
        try {
            elevators.put(elevator.getElevatorId(), elevator);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean updateElevator(Elevator elevator) {
        if (elevators.containsKey(elevator.getElevatorId())) {
            elevators.put(elevator.getElevatorId(), elevator);
            return true;
        }
        return false;
    }
    
    public boolean savePassenger(Passenger passenger) {
        try {
            passengers.put(passenger.getName(), passenger);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public Optional<Passenger> findPassengerByName(String name) {
        return Optional.ofNullable(passengers.get(name));
    }
    
    public List<Passenger> getAllPassengers() {
        return new ArrayList<>(passengers.values());
    }
    
    public List<Passenger> getPassengersInElevator(String elevatorId) {
        return passengers.values().stream()
                .filter(passenger -> elevatorId.equals(passenger.getElevatorId()))
                .collect(Collectors.toList());
    }
}
