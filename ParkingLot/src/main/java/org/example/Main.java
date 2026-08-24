package org.example;

import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ParkingSpot spot1=new ParkingSpot(1,SpotType.BIKE);
        ParkingSpot spot2=new ParkingSpot(2,SpotType.COMPACT);
        ParkingSpot spot3=new ParkingSpot(3,SpotType.LARGE);
        
        ParkingFloor parkingFloor=new ParkingFloor(1, Arrays.asList(spot1,spot2,spot3));
        
        ParkingLot parkingLot=new ParkingLot(List.of(parkingFloor),new FirstAvailableSpotStrategy(),new HourlyPricingStrategy());
        
        Vehicle car= new Vehicle("KA01AB1234",VehicleType.CAR);
        
        Ticket ticket=parkingLot.parkVehicle(car);
        System.out.println("Ticket Id:"+ticket);
        
        double amount=parkingLot.exitVehicle(ticket.getTicketId(),new UPI());
        
        System.out.println("Amount:"+amount);
    }
}