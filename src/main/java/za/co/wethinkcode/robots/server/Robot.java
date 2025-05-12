package za.co.wethinkcode.robots.server;

import java.util.ArrayList;
import java.util.Arrays;

public class Robot {
    private final Position TOP_LEFT = new Position(-100, 200);
    private final Position BOTTOM_RIGHT = new Position(100, -200);
    private String status;
    private final String name;
    private Position position;
    private Direction currentDirection = Direction.NORTH;
    private ArrayList<String> history = new ArrayList<String>();

    public Robot(String name) {
        this.name = name;
        status = "Ready";
        position = new Position(0,0);
    }

    public String getName(){
        return this.name;
    }

    public void getStatus(){
        System.out.println(status);
    }

    public void setStatus(String newStatus){
        this.status = newStatus;
    }

    public Position getPosition(){
        return this.position;
    }

    public boolean updatePosition(int steps){
        int newX = this.position.getX();
        int newY = this.position.getY();

        if (Direction.NORTH.equals(this.currentDirection)) {
            newY = newY + steps;
        } else if (Direction.SOUTH.equals(this.currentDirection)) {
            newY = newY - steps;
        } else if (Direction.WEST.equals(this.currentDirection)) {
            newX = newX - steps;
        } else if (Direction.EAST.equals(this.currentDirection)) {
            newX = newX + steps;
        }

        Position newPosition = new Position(newX, newY);
        if (newPosition.isIn(TOP_LEFT, BOTTOM_RIGHT)) {
            this.position = newPosition;
            return true;
        }
        return false;
    }

    public Direction getCurrentDirection(){
        return this.currentDirection;
    }

    public void setDirection(Direction newDirection) {
        this.currentDirection = newDirection;
    }

    public ArrayList<String> getHistory(){
        return history;
    }

    public void updateHistory(String command){
        String[] commandArray = {"forward", "left", "right", "back"};
        if (Arrays.toString(commandArray).contains((command.split(" ")[0]))) {
            this.history.add(command);
        }
    }

    @Override
    public String toString() {
        return "Robot{" +
                "name='" + name + '\'' +
                ", position=(" + this.getPosition().getX() + "," + this.getPosition().getY() + ")" +
                ", direction=" + this.currentDirection +
                '}';
    }

    public boolean isActive() {
        return this.status.equalsIgnoreCase("Ready") || this.status.equalsIgnoreCase("Active");
    }
}


