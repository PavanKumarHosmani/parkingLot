package org.example;

public class SeatLock {
    private final Show show;
    private final Seat seat;
    private final User user;
    private final Long expiryTime;

    public SeatLock(Show show, Seat seat, User user, Long expiryTime) {
        this.show = show;
        this.seat = seat;
        this.user = user;
        this.expiryTime = expiryTime;
    }
    
    public boolean isExpired(){
        return expiryTime <= System.currentTimeMillis();
    }
    
    public User getUser() {
        return user;
    }
}
