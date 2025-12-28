package service;

import entity.ParkingSpot;
import entity.Ticket;
import entity.Vehicle;
import enums.ParkingSpotType;

import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class ParkingLot {
    private List<ParkingLevel> parkingLevels;
    private static volatile ParkingLot parkingLot;
    private final String name;
    private final Map<String, Ticket> activeTickets;
    private final AtomicInteger ticketCounter;
//    private final List<ParkingObserver> observers;
    public ParkingLot(String name, int levels, int small, int medium, int large) {
        this.name = name;
        this.ticketCounter = new AtomicInteger(0);
        this.activeTickets = new java.util.concurrent.ConcurrentHashMap<>();
//        this.observers = new java.util.ArrayList<>();
        parkingLevels = new java.util.ArrayList<>();
        for (int i = 0; i < levels; i++) {
            parkingLevels.add(new ParkingLevel(i, small, medium, large));
        }
    }

    public static ParkingLot getInstance(String name, int levels, int small, int medium, int large) {
        if(parkingLot == null) {
            synchronized (ParkingLot.class) {
                if(parkingLot == null) {
                    parkingLot = new ParkingLot(name, levels, small, medium, large);
                }
            }
        }
        return parkingLot;
    }

    public synchronized Ticket parkVehicle(Vehicle vehicle) {
        for(ParkingLevel parkingLevel : this.parkingLevels) {
            ParkingSpot parkingSpot = parkingLevel.findAvailableSpot(vehicle);
            if (parkingSpot != null) {
                parkingSpot.parkVehicle(vehicle);
                Ticket allocatedTicket = new Ticket(vehicle, "TICKET-" + ticketCounter.incrementAndGet(), parkingSpot);
                activeTickets.put(allocatedTicket.getTicketId(), allocatedTicket);
                return allocatedTicket;
            }
        }
        return null;
    }

    public synchronized void unparkVehicle(Ticket ticket) {
        ParkingSpot spot = ticket.getAllocatedSpot();
        ParkingLevel level = parkingLevels.get(spot.getLevel());
        level.freeSpot(spot);
        activeTickets.remove(ticket.getVehicle().getLicensePlate());
    }

    public int getAvailableSpotsCount(ParkingSpotType type) {
        return parkingLevels.stream()
                .mapToInt(l -> l.getAvailableSpotCount(type))
                .sum();
    }

    public boolean isFull() {
        for (ParkingSpotType type : ParkingSpotType.values()) {
            if (getAvailableSpotsCount(type) > 0) {
                return false;
            }
        }
        return true;
    }
}
