package entity;

import enums.ParkingSpotType;
import enums.VehicleType;

public class Truck extends Vehicle {
    public Truck(String licensePlate) {
        super(VehicleType.TRUCK, licensePlate);
    }

    @Override
    public boolean canFitInSpot(ParkingSpot spot) {
        return spot.getParkingSpotType().equals(ParkingSpotType.LARGE);
    }
}
