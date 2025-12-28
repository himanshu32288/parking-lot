package service;

import entity.Ticket;
import entity.Vehicle;

import java.util.List;

public class EntryGate {
    private final String gateId;
    private final ParkingLot parkingLot;

    public EntryGate(String gateId, ParkingLot parkingLot) {
        this.gateId = gateId;
        this.parkingLot = parkingLot;
    }

    public Ticket processEntry(Vehicle vehicle) {
        return parkingLot.parkVehicle(vehicle);
    }

    public String getGateId() { return gateId; }
}
