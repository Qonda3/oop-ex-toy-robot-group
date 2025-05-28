package za.co.wethinkcode.robots.server.robots;

import java.util.ArrayList;
import java.util.Arrays;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import za.co.wethinkcode.robots.server.world.World;
import za.co.wethinkcode.robots.server.basic.Direction;
import za.co.wethinkcode.robots.server.basic.Position;
import za.co.wethinkcode.robots.server.config.Config;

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
    private RobotType robotType;
    private boolean reloading;
    private boolean repairing;
    private boolean destroyed;
    private long reloadStartTime;
    private long repairStartTime;

    // Gun configuration
    private int shotDistance;
    private int currentShots;
    private int maxShots;

    // Shield configuration
    private int shieldStrength;
    private int maxShieldStrength;

    // Vision configuration
    private int visibility;

    private Position position;
    private ArrayList<String> history = new ArrayList<String>();
    private Direction currentDirection = Direction.NORTH;

    /**
     * Constructs a new Robot with the given name and type.
     */
    public Robot(String name, RobotType robotType) {
        this(name, robotType, 0, 0);
    }

    public Robot(String name, RobotType robotType, int x, int y) {
        this.name = name;
        this.robotType = robotType;
        this.status = "Ready";
        this.position = new Position(x, y);
        this.reloading = false;
        this.repairing = false;
        this.destroyed = false;
        this.reloadStartTime = 0;
        this.repairStartTime = 0;

        // Configure robot based on type
        this.shotDistance = robotType.getShotDistance();
        this.maxShots = robotType.getMaxShots();
        this.currentShots = this.maxShots;
        this.maxShieldStrength = robotType.getMaxShield();
        this.shieldStrength = this.maxShieldStrength;
        this.visibility = robotType.getVisibility();
    }

    // Legacy constructor for backward compatibility
    public Robot(String name, int x, int y, int shotDistance, int shieldStrength) {
        this.name = name;
        this.robotType = RobotType.SCOUT; // Default to scout for legacy
        this.status = "Ready";
        this.position = new Position(x, y);
        this.reloading = false;
        this.repairing = false;
        this.destroyed = false;
        this.reloadStartTime = 0;
        this.repairStartTime = 0;

        // Configure gun
        this.shotDistance = Math.max(0, Math.min(5, shotDistance));
        this.maxShots = calculateMaxShots(this.shotDistance);
        this.currentShots = this.maxShots;

        // Configure shield
        Config config = Config.getInstance();
        int configMaxShield = config.getMaxShieldStrength();
        this.maxShieldStrength = Math.min(Math.max(0, shieldStrength), configMaxShield);
        this.shieldStrength = this.maxShieldStrength;
        this.visibility = config.getRobotVisibility();
    }

    private int calculateMaxShots(int distance) {
        switch (distance) {
            case 5: return 1;
            case 4: return 2;
            case 3: return 3;
            case 2: return 4;
            case 1: return 5;
            default: return Config.getInstance().getMaxShots();
        }
    }

    public String getName(){
        return this.name;
    }

    public RobotType getRobotType() {
        return this.robotType;
    }

    public void setStatus(String newStatus){
        this.status = newStatus;
    }

    public Position getPosition(){
        return this.position;
    }

    public int getVisibility() {
        return this.visibility;
    }

    /**
     * Attempts to move the robot a number of steps in the current direction.
     */
    public boolean updatePosition(int steps, World world){
        if (destroyed) {
            return false;
        }

        // Cannot move while reloading or repairing
        if (isReloading() || isRepairing()) {
            return false;
        }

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
        if (newPosition.isIn(TOP_LEFT, BOTTOM_RIGHT) && world.isValidPosition(newX, newY)) {
            this.position = newPosition;

            // Check if robot fell into bottomless pit
            if (world.checkBottomlessPit(newX, newY)) {
                this.destroyed = true;
                this.status = "DESTROYED - Fell into bottomless pit";
            }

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

    public boolean isReloading(){
        return this.reloading;
    }

    public void setReloading(boolean reloading){
        this.reloading = reloading;
        if (reloading) {
            this.reloadStartTime = System.currentTimeMillis();
        }
    }

    public boolean isRepairing() {
        return repairing;
    }

    public void setRepairing(boolean repairing){
        this.repairing = repairing;
        if (repairing) {
            this.repairStartTime = System.currentTimeMillis();
        }
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    // Gun-related methods
    public int getShots() {
        return destroyed ? 0 : currentShots;
    }

    public int getMaxShots() {
        return maxShots;
    }

    public int getShotDistance() {
        return shotDistance;
    }

    public boolean fire() {
        if (destroyed || currentShots <= 0) {
            return false;
        }
        currentShots--;
        return true;
    }

    public void reload() {
        if (!destroyed) {
            currentShots = maxShots;
        }
    }

    // Shield-related methods
    public int getShieldStrength() {
        return destroyed ? 0 : shieldStrength;
    }

    public int getMaxShieldStrength() {
        return maxShieldStrength;
    }

    public void setMaxShieldStrength(int maxStrength, World world) {
        int worldMax = world.getMaxShieldStrength();
        this.maxShieldStrength = Math.min(Math.max(0, maxStrength), worldMax);
        this.shieldStrength = Math.min(this.shieldStrength, this.maxShieldStrength);
    }

    public boolean takeDamage() {
        if (destroyed) {
            return false;
        }

        if (shieldStrength > 0) {
            shieldStrength--;
            return true;
        } else {
            // No shield left, robot is destroyed
            destroyed = true;
            status = "DESTROYED - Shot by another robot";
            return false;
        }
    }

    public void repairShield() {
        if (!destroyed) {
            shieldStrength = maxShieldStrength;
        }
    }

    // Timing methods
    public boolean checkReloadComplete(World world) {
        if (!reloading) return true;

        long elapsed = System.currentTimeMillis() - reloadStartTime;
        if (elapsed >= world.getReloadTime() * 1000) {
            setReloading(false);
            reload();
            return true;
        }
        return false;
    }

    public boolean checkRepairComplete(World world) {
        if (!repairing) return true;

        long elapsed = System.currentTimeMillis() - repairStartTime;
        if (elapsed >= world.getRepairTime() * 1000) {
            setRepairing(false);
            repairShield();
            return true;
        }
        return false;
    }

    public boolean isActive() {
        return !destroyed && !reloading && !repairing;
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
                ", type=" + robotType.getDisplayName() +
                ", position=(" + this.getPosition().getX() + "," + this.getPosition().getY() + ")" +
                ", direction=" + this.currentDirection +
                ", status=" + this.status +
                ", shots=" + currentShots + "/" + maxShots +
                ", shield=" + shieldStrength + "/" + maxShieldStrength +
                ", visibility=" + visibility +
                '}';
    }

    public Object getState(){
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode state = mapper.createObjectNode();
        state.put("position", "(" + this.getPosition().getX() + "," + this.getPosition().getY() + ")");
        state.put("direction", this.getCurrentDirection().toString());
        state.put("status", this.status);
        state.put("type", this.robotType.getDisplayName());
        state.put("destroyed", this.destroyed);
        state.put("shots", this.currentShots);
        state.put("maxShots", this.maxShots);
        state.put("shotDistance", this.shotDistance);
        state.put("shield", this.shieldStrength);
        state.put("maxShield", this.maxShieldStrength);
        state.put("visibility", this.visibility);
        state.put("reloading", this.reloading);
        state.put("repairing", this.repairing);
        return state;
    }
}
