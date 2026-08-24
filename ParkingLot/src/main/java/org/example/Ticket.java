package org.example;

import java.time.LocalDateTime;

public class Ticket {
    private String ticketId;
    private Vehicle vehicle;
    private ParkingSpot parkingSpot;
    private long entryTime;
    private Long exitTime;

    public Ticket(String ticketId, Vehicle vehicle, ParkingSpot parkingSpot) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = System.currentTimeMillis();
    }
    
    public void closeTicket() {
        this.exitTime = System.currentTimeMillis();
    }
    
        public String getTicketId() {
            return ticketId;
        }
    
        public Vehicle getVehicle() {
            return vehicle;
        }
        
        public ParkingSpot getParkingSpot() {
            return parkingSpot;
        }
        
        public boolean isActive(){
            return exitTime!=null;
        }

        public long geParkingDuration() {
            long endTime=(exitTime!=null)?exitTime:System.currentTimeMillis();
            return endTime-this.entryTime;
        }
}
