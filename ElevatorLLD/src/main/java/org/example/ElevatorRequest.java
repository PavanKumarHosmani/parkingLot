package org.example;

public class ElevatorRequest {

    private int floor;
    private RequestType requestType;
    private Direction direction;

    public ElevatorRequest(int floor, RequestType requestType, Direction direction) {
        this.floor = floor;
        this.requestType = requestType;
        this.direction = direction;
    }

    public int getFloor() {
        return floor;
    }
    
    public RequestType getRequestType() {
        return requestType;
    }
    
    public Direction getDirection() {
        return direction;
    }
}
