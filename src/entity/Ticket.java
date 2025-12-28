package entity;

import enums.ParkingTicketStatus;

public class Ticket {
    private String ticketId;
    private Vehicle vehicle;
    private ParkingSpot allocatedSpot;
    private long entryTime;
    private long exitTime;
    private ParkingTicketStatus parkingTicketStatus;

    public Ticket(Vehicle vehicle, String ticketId, ParkingSpot allocatedSpot) {
        this.vehicle = vehicle;
        this.ticketId = ticketId;
        this.allocatedSpot = allocatedSpot;
        this.entryTime = System.currentTimeMillis();
        this.parkingTicketStatus = ParkingTicketStatus.ACTIVE;
    }

    public long getParkingDurationInMinutes() {
        long duration = exitTime - entryTime;
        return duration / 60;
    }


    public void setExitTime(long exitTime) {
        this.exitTime = exitTime;
    }

    public String getTicketId() {
        return ticketId;
    }

    public long getExitTime() {
        return exitTime;
    }

    public long getEntryTime() {
        return entryTime;
    }

    public ParkingTicketStatus getParkingTicketStatus() {
        return parkingTicketStatus;
    }

    public ParkingSpot getAllocatedSpot() {
        return allocatedSpot;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void markExit(){
        this.parkingTicketStatus = ParkingTicketStatus.PAID;
    }
}
