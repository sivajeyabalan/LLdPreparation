package com.railway.services;

import com.railway.models.Train;
import com.railway.models.Passenger;
import com.railway.models.Ticket;
import com.railway.repository.RailwayRepository;
import java.util.List;
import java.util.Optional;

public class RailwayService {
    private RailwayRepository railwayRepository;
    
    public RailwayService() {
        this.railwayRepository = new RailwayRepository();
    }
    
    public List<Train> searchTrains(String source, String destination) {
        return railwayRepository.findTrainsByRoute(source, destination);
    }
    
    public Ticket bookTicket(String trainNumber, Passenger passenger, String className) {
        Optional<Train> train = railwayRepository.findTrainByNumber(trainNumber);
        
        if (train.isPresent() && train.get().bookSeat()) {
            String ticketId = generateTicketId();
            double fare = calculateFare(train.get(), className);
            Ticket ticket = new Ticket(ticketId, trainNumber, passenger, 
                    train.get().getSource(), train.get().getDestination(), className, fare);
            
            if (railwayRepository.saveTicket(ticket)) {
                return ticket;
            }
        }
        
        return null;
    }
    
    public boolean cancelTicket(String ticketId) {
        Optional<Ticket> ticket = railwayRepository.findTicketById(ticketId);
        
        if (ticket.isPresent()) {
            Optional<Train> train = railwayRepository.findTrainByNumber(ticket.get().getTrainNumber());
            if (train.isPresent()) {
                train.get().cancelSeat();
                ticket.get().cancel();
                return railwayRepository.updateTicket(ticket.get());
            }
        }
        
        return false;
    }
    
    public Ticket getTicket(String ticketId) {
        return railwayRepository.findTicketById(ticketId).orElse(null);
    }
    
    public List<Train> getAllTrains() {
        return railwayRepository.getAllTrains();
    }
    
    public boolean addTrain(Train train) {
        return railwayRepository.saveTrain(train);
    }
    
    public List<Ticket> getTicketsByPassenger(String passengerName) {
        return railwayRepository.findTicketsByPassenger(passengerName);
    }
    
    private String generateTicketId() {
        return "TKT" + System.currentTimeMillis();
    }
    
    private double calculateFare(Train train, String className) {
        double baseFare = train.getFare();
        switch (className.toUpperCase()) {
            case "AC":
                return baseFare * 2.0;
            case "SLEEPER":
                return baseFare * 1.5;
            case "GENERAL":
                return baseFare;
            default:
                return baseFare;
        }
    }
}
