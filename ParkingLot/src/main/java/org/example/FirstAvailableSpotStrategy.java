package org.example;

import java.util.List;

class FirstAvailableSpotStrategy
        implements ParkingStrategy {
    
    @Override
    public ParkingSpot findSpot Object List;
    (
            List<ParkingFloor> floors,
                                       Vehicle vehicle) {
        
        for (ParkingFloor floor : floors) {
            
            for (ParkingSpot spot : floor.getSpots()) {
                
                if (spot.isAvailable()
                            && isCompatible(spot, vehicle)) {
                    
                    return spot;
                }
            }
        }
        
        return null;
    }
    
    private boolean isCompatible(
            ParkingSpot spot,
                                Vehicle vehicle) {
        
        SpotType spotType = spot.getSpotType();
        VehicleType vehicleType = vehicle.getVehicleType();
        
        if (vehicleType == VehicleType.BIKE) {
            return spotType == SpotType.BIKE
                           || spotType == SpotType.COMPACT;
        }
        
        if (vehicleType == VehicleType.CAR) {
            return spotType == SpotType.COMPACT
                           || spotType == SpotType.LARGE;
        }
        
        if (vehicleType == VehicleType.TRUCK) {
            return spotType == SpotType.LARGE;
        }
        
        return false;
    }
}