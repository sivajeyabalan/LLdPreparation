package com.bus.services;

import com.bus.models.Bus;
import com.bus.models.Passenger;
import com.bus.models.Ticket;
import com.bus.repository.BusRepository;
import java.util.List;
import java.util.Optional;

public class BusService {
    private BusRepository busRepository;
    
    public BusService() {
        this.busRepository = new BusRepository();
    }
    
    public List<Bus> searchBuses(String source, String destination, String date) {
        return busRepository.findBusesByRoute(source, destination);
    }
    
    public Ticket bookTicket(String busNumber, Passenger passenger, int seatNumber) {
        Optional<Bus> bus = busRepository.findBusByNumber(busNumber);
        
        if (bus.isPresent() && bus.get().bookSeat(seatNumber)) {
            String ticketId = generateTicketId();
            double fare = bus.get().getFare();
            Ticket ticket = new Ticket(ticketId, busNumber, passenger, seatNumber, 
                    bus.get().getSource(), bus.get().getDestination(), fare);
            
            if (busRepository.saveTicket(ticket)) {
                return ticket;
            }
        }
        
        return null;
    }
    
    public boolean cancelTicket(String ticketId) {
        Optional<Ticket> ticket = busRepository.findTicketById(ticketId);
        
        if (ticket.isPresent()) {
            Optional<Bus> bus = busRepository.findBusByNumber(ticket.get().getBusNumber());
            if (bus.isPresent()) {
                bus.get().cancelSeat(ticket.get().getSeatNumber());
                ticket.get().cancel();
                return busRepository.updateTicket(ticket.get());
            }
        }
        
        return false;
    }
    
    public Ticket getTicket(String ticketId) {
        return busRepository.findTicketById(ticketId).orElse(null);
    }
    
    public List<Bus> getAllBuses() {
        return busRepository.getAllBuses();
    }
    
    public boolean addBus(Bus bus) {
        return busRepository.saveBus(bus);
    }
    
    private String generateTicketId() {
        return "TKT" + System.currentTimeMillis();
    }
}
