package service;

import entity.ParkingSpot;
import entity.Vehicle;
import enums.ParkingSpotType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLevel {
    private int levelNumber;
    private List<ParkingSpot> parkingSpots;
    private Map<ParkingSpotType, Integer> availableSpotCount;

    ParkingLevel(int levelNumber, int small, int medium, int large) {
        this.levelNumber = levelNumber;
        this.parkingSpots = new ArrayList<>();
        this.availableSpotCount = new HashMap<>();
        for (int i = 0; i < small; i++) {
            parkingSpots.add(new ParkingSpot("S(" + levelNumber + "):" + i, null, ParkingSpotType.SMALL, levelNumber));
        }
        for (int i = 0; i < medium; i++) {
            parkingSpots.add(new ParkingSpot("M(" + levelNumber + "):" + i, null, ParkingSpotType.MEDIUM, levelNumber));
        }
        for (int i = 0; i < large; i++) {
            parkingSpots.add(new ParkingSpot("L(" + levelNumber + "):" + i, null, ParkingSpotType.LARGE, levelNumber));
        }
        availableSpotCount =  new HashMap<>();
        availableSpotCount.put(ParkingSpotType.SMALL, small);
        availableSpotCount.put(ParkingSpotType.MEDIUM, medium);
        availableSpotCount.put(ParkingSpotType.LARGE, large);
    }

    public synchronized ParkingSpot findAvailableSpot(Vehicle vehicle) {
        for (ParkingSpot spot : parkingSpots) {
            if (spot.canFitVehicle(vehicle)) {
                return spot;
            }
        }
        return null;
    }

    public synchronized ParkingSpot reserveSpot(Vehicle vehicle) {
        ParkingSpot spot = findAvailableSpot(vehicle);
        if (spot != null) {
            spot.setVehicle(vehicle);
            return spot;
        }
        return null;
    }

    public void parkVehicle(ParkingSpot spot, Vehicle vehicle) {
        spot.parkVehicle(vehicle);
        availableSpotCount.compute(spot.getParkingSpotType(), (k, v) -> v - 1);
    }

    public void freeSpot(ParkingSpot spot) {
        spot.unparkVehicle();
        availableSpotCount.compute(spot.getParkingSpotType(), (k, v) -> v + 1);
    }

    public int getAvailableSpotCount(ParkingSpotType type) {
        return availableSpotCount.getOrDefault(type, 0);
    }

    public int getLevelNumber() { return levelNumber; }

}
