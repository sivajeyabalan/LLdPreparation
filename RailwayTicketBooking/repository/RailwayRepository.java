package com.railway.repository;

import com.railway.models.Train;
import com.railway.models.Ticket;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class RailwayRepository {
    private Map<String, Train> trains;
    private Map<String, Ticket> tickets;
    
    public RailwayRepository() {
        this.trains = new ConcurrentHashMap<>();
        this.tickets = new ConcurrentHashMap<>();
        initializeTrains();
    }
    
    private void initializeTrains() {
        // Initialize with some sample trains
        Train train1 = new Train("12345", "Express Train", "Mumbai", "Delhi", "08:00");
        Train train2 = new Train("67890", "Superfast", "Delhi", "Bangalore", "14:30");
        Train train3 = new Train("11111", "Local", "Chennai", "Hyderabad", "06:00");
        
        trains.put(train1.getTrainNumber(), train1);
        trains.put(train2.getTrainNumber(), train2);
        trains.put(train3.getTrainNumber(), train3);
    }
    
    public boolean saveTrain(Train train) {
        try {
            trains.put(train.getTrainNumber(), train);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public Optional<Train> findTrainByNumber(String trainNumber) {
        return Optional.ofNullable(trains.get(trainNumber));
    }
    
    public List<Train> getAllTrains() {
        return new ArrayList<>(trains.values());
    }
    
    public List<Train> findTrainsByRoute(String source, String destination) {
        return trains.values().stream()
                .filter(train -> train.getSource().equalsIgnoreCase(source) && 
                               train.getDestination().equalsIgnoreCase(destination))
                .collect(Collectors.toList());
    }
    
    public boolean saveTicket(Ticket ticket) {
        try {
            tickets.put(ticket.getTicketId(), ticket);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public Optional<Ticket> findTicketById(String ticketId) {
        return Optional.ofNullable(tickets.get(ticketId));
    }
    
    public List<Ticket> getAllTickets() {
        return new ArrayList<>(tickets.values());
    }
    
    public List<Ticket> findTicketsByPassenger(String passengerName) {
        return tickets.values().stream()
                .filter(ticket -> ticket.getPassenger().getName().equalsIgnoreCase(passengerName))
                .collect(Collectors.toList());
    }
    
    public boolean updateTicket(Ticket ticket) {
        if (tickets.containsKey(ticket.getTicketId())) {
            tickets.put(ticket.getTicketId(), ticket);
            return true;
        }
        return false;
    }
}
