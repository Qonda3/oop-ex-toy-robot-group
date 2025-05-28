package za.co.wethinkcode.robots.server;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Random;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import za.co.wethinkcode.robots.server.Position;

/**
 * Represents a robot with a name, position, direction, status,
 * and command history within a bounded 2D grid.
 */
public class Robot {
    private final Position TOP_LEFT = new Position(-100, 200);
    private final Position BOTTOM_RIGHT = new Position(100, -200);
    public static final Position CENTRE = new Position(0,0);

    private String status;
    private String name;
    private boolean reloading;
    private boolean repairing;

    private Position position;
    private ArrayList<String> history = new ArrayList<String>();
    private Direction currentDirection = Direction.NORTH;

    /**
     * Constructs a new Robot with the given name.
     * Initializes direction to NORTH, position to (0,0), and status to "Ready".
     *
     * @param name the name of the robot
     */
    public Robot(String name) {
        this(name, 0, 0);
    }

    public Robot(String name, int x, int y) {
        this.name = name;
        this.status = "Ready";
        this.position = new Position(x, y);
        this.reloading = false;
        this.repairing = false;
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
    public void setRepairing(boolean repairing){
        this.repairing = repairing;
    }

    /**
     * Gets the number of shots the robot has.
     *
     * @return the number of shots
     */
    public int getShots() {
        // Default to 3 shots for now
        return 3;
    }

    /**
     * Fires the robot's weapon, reducing the number of shots.
     */
    public void fire() {
        // This would normally reduce the number of shots
        // For now, this is just a placeholder
    }

    /**
     * Indicates whether the robot is currently active.
     *
     * @return true if the robot is active, false otherwise
     */
    public boolean isActive() {
        return "Ready".equals(status) || !repairing;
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

    public Object getState(){
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode state = mapper.createObjectNode();
        state.put("position", "(" + this.getPosition().getX() + "," + this.getPosition().getY() + ")");
        state.put("direction", this.getCurrentDirection().toString());
        state.put("status", this.status);
        return state;
    }
}




