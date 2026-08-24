package org.example;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {
    private int floorNumber;
    private List<ParkingSpot> spot;

    public ParkingFloor(int floorNumber, List<ParkingSpot> spot) {
        this.floorNumber = floorNumber;
        this.spot = spot;
    }
    
    public ParkingSpot findAvailableSpot(Vehicle vehicle) {
        for (ParkingSpot spot : spot) {
            if (spot.isAvailable() && isCompaitable(spot,vehicle)) {
                return spot;
            }
        }
        return null;
    }

    private boolean isCompaitable(ParkingSpot spot, Vehicle vehicle) {
        
        if(vehicle.getVehicleType()==VehicleType.BIKE){
            return spot.getSpotType()==SpotType.BIKE;
        }
        
        if(vehicle.getVehicleType()==VehicleType.CAR){
            return spot.getSpotType()==SpotType.COMPACT;
        }
        
        if(vehicle.getVehicleType()==VehicleType.TRUCK){
            return spot.getSpotType()==SpotType.LARGE;
        }
        
        return false;
    }
}
