package za.co.wethinkcode.robots.server;

import java.util.ArrayList;
import java.util.Arrays;

public class Robot {
    // Define the world boundaries
    private final Position TOP_LEFT = new Position(-100, 200);
    private final Position BOTTOM_RIGHT = new Position(100, -200);

    private String status;
    private final String name;
    private Position position;
    private Direction currentDirection = Direction.NORTH;
    private ArrayList<String> history = new ArrayList<String>();

    private int shots = 3;

    // Constructor for Robot
    public Robot(String name) {
        this.name = name;
        status = "Ready";
        position = new Position(0,0);
    }

    public int getShots() {
        return this.shots;
    }

    public boolean fire() {
        if (this.shots > 0){
            this.shots--;
            return true;
        }
        return false;
    }


    // Returns the robot's name
    public String getName(){
        return this.name;
    }

    // Prints the current status to the console
    public void getStatus(){
        System.out.println(status);
    }

    // Sets a new status
    public void setStatus(String newStatus){
        this.status = newStatus;
    }

    // Gets the robot's current position
    public Position getPosition(){
        return this.position;
    }

    // Updates the robot's position if within the world boundaries
    public boolean updatePosition(int steps){
        int newX = this.position.getX();
        int newY = this.position.getY();

        // Move based on current direction
        if (Direction.NORTH.equals(this.currentDirection)) {
            newY += steps;
        } else if (Direction.SOUTH.equals(this.currentDirection)) {
            newY -= steps;
        } else if (Direction.WEST.equals(this.currentDirection)) {
            newX -= steps;
        } else if (Direction.EAST.equals(this.currentDirection)) {
            newX += steps;
        }

        // Only update if the new position is valid
        Position newPosition = new Position(newX, newY);
        if (newPosition.isIn(TOP_LEFT, BOTTOM_RIGHT)) {
            this.position = newPosition;
            return true;
        }
        return false;
    }

    // Returns the current direction
    public Direction getCurrentDirection(){
        return this.currentDirection;
    }

    // Updates the direction
    public void setDirection(Direction newDirection) {
        this.currentDirection = newDirection;
    }

    // Returns the history of movement commands
    public ArrayList<String> getHistory(){
        return history;
    }

    // Adds a movement command to history
    public void updateHistory(String command){
        String[] commandArray = {"forward", "left", "right", "back"};
        if (Arrays.toString(commandArray).contains((command.split(" ")[0]))) {
            this.history.add(command);
        }
    }

    // String representation of the robot
    @Override
    public String toString() {
        return "Robot{" +
                "name='" + name + '\'' +
                ", position=(" + this.getPosition().getX() + "," + this.getPosition().getY() + ")" +
                ", direction=" + this.currentDirection +
                '}';
    }

    // Checks if the robot is in an active state
    public boolean isActive() {
        return this.status.equalsIgnoreCase("Ready") || this.status.equalsIgnoreCase("Active");
    }
}


