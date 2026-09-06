package org.example;

public class Door {
    private DoorState doorState;
    
    public DoorState getDoorState() {
        return doorState;
    }
    
    public void setDoorStateOPEN(DoorState doorState) {
        if(doorState==DoorState.OPEN) {
            return;
        }
        this.doorState = DoorState.OPEN;
        System.out.println("Door OPEN");
    }
    
    public void setDoorStateCLOSE(DoorState doorState)
    {
        if(doorState==DoorState.CLOSED) {
            return;
        }
        this.doorState = DoorState.CLOSED;
        System.out.println("Door CLOSED");
        
    }
}
