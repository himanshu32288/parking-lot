package entity;

import enums.VehicleType;

public class MotorCycle extends Vehicle {

    public MotorCycle(String licensePlate) {
        super(VehicleType.MOTORCYCLE, licensePlate);
    }

    @Override
    public boolean canFitInSpot(ParkingSpot spot) {
        return true;
    }
}
