package org.example;

import java.util.List;

public interface SeatLockService {
    boolean lockSeat(Show show, List<Seat> seatList,User user);
    void unlockSeat(Show show, List<Seat> seatList,User user);
    boolean isLocked(Show show, Seat seat);
    
    
}
