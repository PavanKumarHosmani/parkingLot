package org.example;

public class HourlyPricingStrategy implements PricingStrategy {

    @Override
    public double calculateFee(Ticket ticket) {
        long duration=ticket.geParkingDuration();
        
        long hours=(long) Math.ceil(duration/(1000.0*60*60));
        if(hours==0){
            return 1;
        }
        
        switch (ticket.getVehicle().getVehicleType()){
            case CAR -> {
                return hours*40;
            }
            case TRUCK -> {
                return hours*80;
            }
            case BIKE ->  {
                return hours*20;
            }
            default -> {
                throw new RuntimeException("Unknown vehicle type");
            }
        }
        
    }
}
