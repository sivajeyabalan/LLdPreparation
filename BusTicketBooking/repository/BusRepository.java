package com.bus.repository;

import com.bus.models.Bus;
import com.bus.models.Ticket;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class BusRepository {
    private Map<String, Bus> buses;
    private Map<String, Ticket> tickets;
    
    public BusRepository() {
        this.buses = new ConcurrentHashMap<>();
        this.tickets = new ConcurrentHashMap<>();
        initializeBuses();
    }
    
    private void initializeBuses() {
        // Initialize with some sample buses
        Bus bus1 = new Bus("BUS001", "Express Bus", "Mumbai", "Delhi", "08:00", 50);
        Bus bus2 = new Bus("BUS002", "Luxury Bus", "Delhi", "Bangalore", "14:30", 40);
        Bus bus3 = new Bus("BUS003", "Local Bus", "Chennai", "Hyderabad", "06:00", 30);
        
        buses.put(bus1.getBusNumber(), bus1);
        buses.put(bus2.getBusNumber(), bus2);
        buses.put(bus3.getBusNumber(), bus3);
    }
    
    public boolean saveBus(Bus bus) {
        try {
            buses.put(bus.getBusNumber(), bus);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public Optional<Bus> findBusByNumber(String busNumber) {
        return Optional.ofNullable(buses.get(busNumber));
    }
    
    public List<Bus> getAllBuses() {
        return new ArrayList<>(buses.values());
    }
    
    public List<Bus> findBusesByRoute(String source, String destination) {
        return buses.values().stream()
                .filter(bus -> bus.getSource().equalsIgnoreCase(source) && 
                               bus.getDestination().equalsIgnoreCase(destination))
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
    
    public boolean updateTicket(Ticket ticket) {
        if (tickets.containsKey(ticket.getTicketId())) {
            tickets.put(ticket.getTicketId(), ticket);
            return true;
        }
        return false;
    }
}
