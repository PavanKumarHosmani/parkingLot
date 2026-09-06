package org.example;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Elevator {
    private int id;
    private int currentFloor;
    private Direction direction;
    private Door door;
    private final Set<Integer> requestedFloors;


    public Elevator(Set<Integer> requestedFloors, Door door, Direction direction, int currentFloor, int id) {
        this.requestedFloors = new HashSet<>();
        this.door = new Door();
        this.direction =  Direction.IDLE;
        this.currentFloor = 0;
        this.id = id;
    }
    
    public void addRequested(Integer floor) {
        this.requestedFloors.add(floor);
    }
    
    public void moveUp() {
        currentFloor++;
        direction = Direction.UP;
        System.out.println("Elevator "+id+ "moved to floor "+currentFloor);
    }

    public void moveDown() {
        currentFloor--;
        direction = Direction.DOWN;
        System.out.println("Elevator "+id+ "moved to floor "+currentFloor);
    }
    
    
}
