package entity;

import enums.ParkingSpotType;
import enums.VehicleType;

public class Car extends Vehicle{

    public Car(String licensePlate) {
        super(VehicleType.CAR, licensePlate);
    }

    @Override
    public boolean canFitInSpot(ParkingSpot spot) {
        return spot.getParkingSpotType().equals(ParkingSpotType.MEDIUM)
                || spot.getParkingSpotType().equals(ParkingSpotType.LARGE);
    }
}
