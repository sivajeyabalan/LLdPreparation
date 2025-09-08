package com.lift.services;

import com.lift.models.Lift;
import com.lift.models.Passenger;
import com.lift.repository.LiftRepository;
import java.util.List;
import java.util.Optional;

public class LiftService {
    private LiftRepository liftRepository;
    
    public LiftService() {
        this.liftRepository = new LiftRepository();
    }
    
    public boolean callLift(int currentFloor, int destinationFloor) {
        Optional<Lift> availableLift = liftRepository.findAvailableLift();
        
        if (availableLift.isPresent()) {
            Lift lift = availableLift.get();
            lift.addFloorRequest(currentFloor);
            lift.addFloorRequest(destinationFloor);
            lift.setMoving(true);
            lift.moveToFloor(currentFloor);
            return true;
        }
        
        return false;
    }
    
    public boolean enterLift(Passenger passenger) {
        Optional<Lift> availableLift = liftRepository.findLiftAtFloor(passenger.getCurrentFloor());
        
        if (availableLift.isPresent()) {
            Lift lift = availableLift.get();
            if (lift.addPassenger(passenger)) {
                passenger.enterLift(lift.getLiftId());
                return true;
            }
        }
        
        return false;
    }
    
    public boolean selectFloor(String passengerName, int destinationFloor) {
        Optional<Passenger> passenger = liftRepository.findPassengerByName(passengerName);
        
        if (passenger.isPresent() && passenger.get().isInLift()) {
            Optional<Lift> lift = liftRepository.findLiftById(passenger.get().getLiftId());
            if (lift.isPresent()) {
                lift.get().addFloorRequest(destinationFloor);
                passenger.get().setDestinationFloor(destinationFloor);
                return true;
            }
        }
        
        return false;
    }
    
    public boolean exitLift(String passengerName) {
        Optional<Passenger> passenger = liftRepository.findPassengerByName(passengerName);
        
        if (passenger.isPresent() && passenger.get().isInLift()) {
            Optional<Lift> lift = liftRepository.findLiftById(passenger.get().getLiftId());
            if (lift.isPresent()) {
                lift.get().removePassenger(passenger.get());
                passenger.get().exitLift();
                return true;
            }
        }
        
        return false;
    }
    
    public List<Lift> getAllLifts() {
        return liftRepository.getAllLifts();
    }
    
    public List<Passenger> getAllPassengers() {
        return liftRepository.getAllPassengers();
    }
    
    public void moveLift(String liftId, int floor) {
        Optional<Lift> lift = liftRepository.findLiftById(liftId);
        if (lift.isPresent()) {
            lift.get().moveToFloor(floor);
        }
    }
}
