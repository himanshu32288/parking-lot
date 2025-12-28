package entity;

import enums.ParkingSpotType;

public class ParkingSpot {
    private final String spotId;
    private Vehicle vehicle;
    private final ParkingSpotType parkingSpotType;
    private final int level;

    public ParkingSpot(String spotId, Vehicle vehicle, ParkingSpotType parkingSpotType, int level) {
        this.spotId = spotId;
        this.vehicle = vehicle;
        this.parkingSpotType = parkingSpotType;
        this.level = level;
    }

    public synchronized boolean isAvailable() {
        return vehicle == null;
    }

    public synchronized boolean canFitVehicle(Vehicle vehicle) {
        return vehicle.canFitInSpot(this) && isAvailable();
    }

    public String getSpotId() {
        return spotId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public int getLevel() {
        return level;
    }

    public ParkingSpotType getParkingSpotType() {
        return parkingSpotType;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void parkVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void unparkVehicle() {
        this.vehicle = null;
    }
}
