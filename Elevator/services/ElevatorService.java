package com.elevator.services;

import com.elevator.models.Elevator;
import com.elevator.models.Passenger;
import com.elevator.repository.ElevatorRepository;
import java.util.List;
import java.util.Optional;

public class ElevatorService {
    private ElevatorRepository elevatorRepository;
    
    public ElevatorService() {
        this.elevatorRepository = new ElevatorRepository();
    }
    
    public boolean callElevator(int currentFloor, int destinationFloor) {
        Optional<Elevator> availableElevator = elevatorRepository.findAvailableElevator();
        
        if (availableElevator.isPresent()) {
            Elevator elevator = availableElevator.get();
            elevator.addFloorRequest(currentFloor);
            elevator.addFloorRequest(destinationFloor);
            elevator.setMoving(true);
            elevator.moveToFloor(currentFloor);
            return true;
        }
        
        return false;
    }
    
    public boolean enterElevator(Passenger passenger) {
        Optional<Elevator> availableElevator = elevatorRepository.findElevatorAtFloor(passenger.getCurrentFloor());
        
        if (availableElevator.isPresent()) {
            Elevator elevator = availableElevator.get();
            if (elevator.addPassenger(passenger)) {
                passenger.enterElevator(elevator.getElevatorId());
                return true;
            }
        }
        
        return false;
    }
    
    public boolean selectFloor(String passengerName, int destinationFloor) {
        Optional<Passenger> passenger = elevatorRepository.findPassengerByName(passengerName);
        
        if (passenger.isPresent() && passenger.get().isInElevator()) {
            Optional<Elevator> elevator = elevatorRepository.findElevatorById(passenger.get().getElevatorId());
            if (elevator.isPresent()) {
                elevator.get().addFloorRequest(destinationFloor);
                passenger.get().setDestinationFloor(destinationFloor);
                return true;
            }
        }
        
        return false;
    }
    
    public boolean exitElevator(String passengerName) {
        Optional<Passenger> passenger = elevatorRepository.findPassengerByName(passengerName);
        
        if (passenger.isPresent() && passenger.get().isInElevator()) {
            Optional<Elevator> elevator = elevatorRepository.findElevatorById(passenger.get().getElevatorId());
            if (elevator.isPresent()) {
                elevator.get().removePassenger(passenger.get());
                passenger.get().exitElevator();
                return true;
            }
        }
        
        return false;
    }
    
    public List<Elevator> getAllElevators() {
        return elevatorRepository.getAllElevators();
    }
    
    public List<Passenger> getAllPassengers() {
        return elevatorRepository.getAllPassengers();
    }
}
