package org.example;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class SeatLockserviceImpl implements SeatLockService {

    private final Map<Show,Map<Seat, SeatLock>> locks=new HashMap<>();
    private final long lockDuration=5*60*1000;
    
    private final ScheduledExecutorService scheduledExecutor=new ScheduledThreadPoolExecutor(1);
    

    @Override
    public synchronized boolean lockSeat(Show show, List<Seat> seatList, User user) {
        Map<Seat, SeatLock> seatLocks=locks.computeIfAbsent(show,k->new HashMap<>());
        
        for(Seat seat:seatList){
            SeatLock existingLock=seatLocks.get(seat);
            
            if(existingLock!=null && !existingLock.isExpired()){
                return false;
            }
        }
        
        long exiryTime=System.currentTimeMillis()+lockDuration;
        
        for(Seat seat:seatList){
            seatLocks.put(seat,new SeatLock(show,seat,user,exiryTime));
        }
        
        scheduledExecutor.schedule(()->unlockSeat(show,seatList,user),exiryTime, TimeUnit.MINUTES);
        return true;
    }
    
    @Override
    public void unlockSeat(Show show, List<Seat> seatList, User user) {
        Map<Seat, SeatLock> showLocks=locks.get(show);
        
        if(seatList==null){
            return;
        }
        
        for (Seat seat : seatList) {
            SeatLock seatLock=showLocks.get(seat);
            if(seatLock!=null &&  !seatLock.getUser().equals(user)){
                showLocks.remove(seat);
            }
        }
    }
    
    @Override
    public boolean isLocked(Show show, Seat seat) {
        Map<Seat, SeatLock> showLocks=locks.get(show);
        if(showLocks==null){
            return false;
        }
        SeatLock seatLock=showLocks.get(seat);
        if(seatLock==null){
            return false;
        }
        if(seatLock.isExpired()){
            showLocks.remove(seat);
            return false;
        }
        return true;
    }
}
