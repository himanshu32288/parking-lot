package service;

import entity.Ticket;
import enums.VehicleType;

import java.util.HashMap;
import java.util.Map;

public class HourBasedPriceCalculation implements PriceCalculationStrategy {
    private final Map<VehicleType, Double> hourlyRates;

    public HourBasedPriceCalculation() {
        hourlyRates = new HashMap<>();
        hourlyRates.put(VehicleType.MOTORCYCLE, 10.0);
        hourlyRates.put(VehicleType.CAR, 25.0);
        hourlyRates.put(VehicleType.TRUCK, 40.0);
    }

    @Override
    public double calculatePrice(Ticket ticket) {
        long minutes = ticket.getParkingDurationInMinutes();
        double hours = Math.ceil(minutes);
        double rate = hourlyRates.get(ticket.getVehicle().getVehicleType());
        return hours * rate;
    }
}
