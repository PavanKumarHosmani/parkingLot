package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ParkingLot {
    private List<ParkingFloor> parkingFloors;
    private PricingStrategy pricingStrategy;
    private PaymentStrategy paymentStrategy;
    private TicketManager ticketManager;

public ParkingLot(List<ParkingFloor> parkingFloors, PricingStrategy pricingStrategy, PaymentStrategy paymentStrategy, TicketManager ticketManager) {
    this.parkingFloors = parkingFloors;
    this.pricingStrategy = pricingStrategy;
    this.paymentStrategy = paymentStrategy;
    this.ticketManager = new TicketManager();
}
    
    public ParkingSpot findParkingSpot(Vehicle vehicle){
        for(ParkingFloor pf:parkingFloors){
            ParkingSpot parkingSpot=pf.findAvailableSpot(vehicle);
            
            if(parkingSpot!=null) {
                return parkingSpot;
            }
        }
        return null;
    }
    
    public Ticket parkVehicle(Vehicle vehicle){
        ParkingSpot parkingSpot=findParkingSpot(vehicle);
        if(parkingSpot==null){
            throw new RuntimeException("Parking Spot not found");
        }
        parkingSpot.parkVehicle(vehicle);
        
        System.out.println("Parking Vehicle "+vehicle.getVehicleNumber());
        
        String ticketId= UUID.randomUUID().toString();
        Ticket ticket=new Ticket(ticketId,vehicle,parkingSpot);
        ticketManager.addTicket(ticket);
        return ticket;
    }
    
    public double exitVehicle(String ticketId, PaymentStrategy paymentStrategy){
        Ticket ticket=ticketManager.getTicket(ticketId);
        if(ticket==null){
            throw new IllegalStateException("Ticket already Closed");
        }
        ticket.closeTicket();
        
        double amount=pricingStrategy.calculateFee(ticket);
        PaymentStatus status=paymentStrategy.pay(amount);
        
        if(status!=PaymentStatus.SUCCESS){
                throw new IllegalStateException("Payment Status "+status);
        }
        
        ticketManager.removeTicket(ticketId);
        ticket.getParkingSpot().removeVehicle();
        return amount;
    }
}
