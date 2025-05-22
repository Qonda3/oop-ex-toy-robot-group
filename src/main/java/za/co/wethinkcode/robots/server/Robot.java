
package za.co.wethinkcode.robots.server;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Random;
import org.json.JSONObject;

import netscape.javascript.JSObject;

import javax.swing.text.Position;

/**
 * Represents a robot with a name, position, direction, status,
 * and command history within a bounded 2D grid.
 */
public class Robot {
    private final Position TOP_LEFT = new Position(-100, 200);
    private final Position BOTTOM_RIGHT = new Position(100, -200);
    public static final Position CENTRE = new Position(0,0);
    
    
    
    Random random = new Random();
    private int x_coordinate = random.nextInt(-100,100);
    private int y_coordinate = random.nextInt(-200, 200);

    
    private String status;
    private String name;
    private boolean reloading;
    private boolean repairing;
    
    private Position position;
    private ArrayList<String> history = new ArrayList<String>();
    private Direction currentDirection = Direction.NORTH;

    private int shots = 3;

    /**
     * Constructs a new Robot with the given name.
     * Initializes direction to NORTH, position to (0,0), and status to "Ready".
     *
     * @param name the name of the robot
     */
    public Robot(String name) {
        this.name = name;
        this.status = "Ready";
        this.position = new Position(x_coordinate,y_coordinate);
        this.reloading = false;
        this.repairing = false;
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

    /**
     * Returns the name of the robot.
     *
     * @return the robot's name
     */
    public String getName(){
        return this.name;
    }

    /**
     * Prints the current status of the robot.
     */
    public void getStatus(){
        System.out.println(status);
    }

    /**
     * Sets the robot's status to the provided value.
     *
     * @param newStatus the new status
     */
    public void setStatus(String newStatus){
        this.status = newStatus;
    }

    /**
     * Returns the current position of the robot.
     *
     * @return the robot's position
     */
    public Position getPosition(){
        return this.position;
    }

    /**
     * Attempts to move the robot a number of steps in the current direction.
     * Checks that the new position is within the allowed boundaries.
     *
     * @param steps the number of steps to move
     * @return true if the position was updated successfully, false otherwise
     */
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
        if (newPosition.isIn(TOP_LEFT,BOTTOM_RIGHT)){
            this.position = newPosition;
            return true;
        }
        return false;
    }

    /**
     * Returns the current direction the robot is facing.
     *
     * @return the robot's current direction
     */
    public Direction getCurrentDirection(){
        return this.currentDirection;
    }

    /**
     * Sets the robot's direction to the given direction.
     *
     * @param newDirection the new direction to face
     */
    public void setDirection(Direction newDirection) {
        this.currentDirection = newDirection;
    }

    /**
     * Returns the history of accepted movement commands.
     *
     * @return the command history list
     */
    public ArrayList<String> getHistory(){
        return history;
    }
    public boolean isReloading(){
        return this.reloading;
    }

    public void setReloading(boolean reloading){
        this.reloading = reloading;

    }
    public boolean isRepairing() {
        return repairing;
    }
    public void setRepairing(boolan repairing){
        this.repairing = repairing;
    }


    /**
     * Updates the history with the given command if it is a recognized movement command.
     *
     * @param command the command to record
     */
    public void updateHistory(String command){
        String[] commandArray = {"forward", "left", "right", "back"};
        if (Arrays.toString(commandArray).contains((command.split(" ")[0]))) {
            this.history.add(command);
        }
    }
        /**
     * Returns a string representation of the robot object.
     * This includes the robot's name, current position (x, y),
     * and the direction it is facing.
     *
     * @return a formatted string describing the robot's current state
     */
    @Override
    public String toString() {
        return "Robot{" +
                "name='" + name + '\'' +
                ", position=(" + this.getPosition().getX() + "," + this.getPosition().getY() + ")" +
                ", direction=" + this.currentDirection +
                '}';
    }

    public JSObject getState(){
        JSONObject state = new JSONObject(new LinkedHashMap<>());
        state.put("position", this.getPosition());
        state.put("direction", this.getCurrentDirection());
        state.put("status", this.status);
        return state;
    }


}


