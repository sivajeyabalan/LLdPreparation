package com.lift.repository;

import com.lift.models.Lift;
import com.lift.models.Passenger;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class LiftRepository {
    private Map<String, Lift> lifts;
    private Map<String, Passenger> passengers;
    
    public LiftRepository() {
        this.lifts = new ConcurrentHashMap<>();
        this.passengers = new ConcurrentHashMap<>();
        initializeLifts();
    }
    
    private void initializeLifts() {
        // Initialize with 2 lifts
        lifts.put("LIFT1", new Lift("LIFT1", 10, 8));
        lifts.put("LIFT2", new Lift("LIFT2", 10, 8));
    }
    
    public Optional<Lift> findAvailableLift() {
        return lifts.values().stream()
                .filter(lift -> !lift.isFull())
                .findFirst();
    }
    
    public Optional<Lift> findLiftAtFloor(int floor) {
        return lifts.values().stream()
                .filter(lift -> lift.getCurrentFloor() == floor)
                .findFirst();
    }
    
    public Optional<Lift> findLiftById(String liftId) {
        return Optional.ofNullable(lifts.get(liftId));
    }
    
    public List<Lift> getAllLifts() {
        return new ArrayList<>(lifts.values());
    }
    
    public boolean saveLift(Lift lift) {
        try {
            lifts.put(lift.getLiftId(), lift);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean updateLift(Lift lift) {
        if (lifts.containsKey(lift.getLiftId())) {
            lifts.put(lift.getLiftId(), lift);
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
    
    public List<Passenger> getPassengersInLift(String liftId) {
        return passengers.values().stream()
                .filter(passenger -> liftId.equals(passenger.getLiftId()))
                .collect(Collectors.toList());
    }
}
