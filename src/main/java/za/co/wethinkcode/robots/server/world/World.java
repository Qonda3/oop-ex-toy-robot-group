package za.co.wethinkcode.robots.server.world;

import za.co.wethinkcode.robots.server.basic.Direction;
import za.co.wethinkcode.robots.server.config.Config;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.robots.RobotType;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * Represents the game world. Manages its size, robots, and obstacles.
 */
public class World {
    private final int width;
    private final int height;
    private final List<Obstacle> obstacles;
    private final ConcurrentMap<String, Robot> robots;
    private final Config config;

    // Combat configuration - now loaded from config
    private int maxShieldStrength;
    private int reloadTime;
    private int repairTime;

    public World() {
        this.config = Config.getInstance();
        
        // Validate configuration before using it
        if (!config.isValid()) {
            System.err.println("Invalid configuration detected, using safe defaults");
        }
        
        this.width = config.getWorldWidth();
        this.height = config.getWorldHeight();
        this.maxShieldStrength = config.getMaxShieldStrength();
        this.reloadTime = config.getReloadTime();
        this.repairTime = config.getRepairTime();
        
        this.obstacles = new ArrayList<>();
        this.robots = new ConcurrentHashMap<>();

        // Load obstacles from configuration
        loadObstaclesFromConfig();
        
        System.out.println("World initialized:");
        System.out.println("  Size: " + width + "x" + height);
        System.out.println("  Reload time: " + reloadTime + "s");
        System.out.println("  Repair time: " + repairTime + "s");
        System.out.println("  Max shield: " + maxShieldStrength);
        System.out.println("  Obstacles loaded: " + obstacles.size());
        System.out.println("  Available robot types: SNIPER, TANK, SCOUT");
    }

    public World(int width, int height) {
        this.config = Config.getInstance();
        this.width = width;
        this.height = height;
        this.maxShieldStrength = config.getMaxShieldStrength();
        this.reloadTime = config.getReloadTime();
        this.repairTime = config.getRepairTime();
        
        this.obstacles = new ArrayList<>();
        this.robots = new ConcurrentHashMap<>();

        // Load obstacles from configuration
        loadObstaclesFromConfig();
    }

    private void loadObstaclesFromConfig() {
        List<Config.ObstacleConfig> obstacleConfigs = config.getObstacles();
        
        for (Config.ObstacleConfig obstacleConfig : obstacleConfigs) {
            Obstacle obstacle = new Obstacle(
                obstacleConfig.topLeftX,
                obstacleConfig.topLeftY,
                obstacleConfig.bottomRightX,
                obstacleConfig.bottomRightY,
                obstacleConfig.type
            );
            
            if (addObstacle(obstacle)) {
                System.out.println("Loaded obstacle: " + obstacle);
            } else {
                System.err.println("Failed to load obstacle: " + obstacleConfig);
            }
        }
    }

    // Getters for world properties
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getMaxShieldStrength() { return maxShieldStrength; }
    public int getReloadTime() { return reloadTime; }
    public int getRepairTime() { return repairTime; }

    // Setters for world configuration
    public void setMaxShieldStrength(int maxShieldStrength) {
        this.maxShieldStrength = Math.max(0, maxShieldStrength);
    }

    public void setReloadTime(int reloadTime) {
        this.reloadTime = Math.max(1, reloadTime);
    }

    public void setRepairTime(int repairTime) {
        this.repairTime = Math.max(1, repairTime);
    }

    public boolean addObstacle(Obstacle obstacle) {
        // Check if this obstacle overlaps with any existing obstacle
        for (Obstacle existing : obstacles) {
            if (obstacle.overlaps(existing)) {
                System.out.println("DEBUG: Obstacle overlaps with existing obstacle");
                return false;
            }
        }
        obstacles.add(obstacle);
        return true;
    }

    public List<Obstacle> getObstacles() {
        return obstacles;
    }

    public boolean addRobot(Robot robot) {
        // Check if robot name already exists
        if (robots.containsKey(robot.getName())) {
            return false;
        }

        // Check if position is valid
        if (!isValidPosition(robot.getPosition().getX(), robot.getPosition().getY())) {
            return false;
        }

        // Ensure robot's shield doesn't exceed world maximum
        robot.setMaxShieldStrength(robot.getMaxShieldStrength(), this);

        robots.put(robot.getName(), robot);
        return true;
    }

    public Robot getRobot(String name) {
        return robots.get(name);
    }

    public List<String> getRobotNames() {
        return new ArrayList<>(robots.keySet());
    }

    public boolean isValidPosition(int x, int y) {
        // Check if position is within world boundaries
        if (x < -width / 2 || x > width / 2 || y < -height / 2 || y > height / 2) {
            System.out.println("DEBUG: Position (" + x + "," + y + ") is outside world boundaries");
            return false;
        }

        // Check if position collides with any obstacle that blocks movement
        for (Obstacle obstacle : obstacles) {
            if (obstacle.contains(x, y) && obstacle.blocksMovement()) {
                System.out.println("DEBUG: Position (" + x + "," + y + ") collides with " +
                        obstacle.getType() + " obstacle");
                return false;
            }
        }

        // Check if position is occupied by another robot
        for (Robot robot : robots.values()) {
            if (robot.getPosition().getX() == x && robot.getPosition().getY() == y) {
                System.out.println("DEBUG: Position (" + x + "," + y + ") is occupied by robot " + robot.getName());
                return false;
            }
        }

        return true;
    }

    public boolean checkBottomlessPit(int x, int y) {
        for (Obstacle obstacle : obstacles) {
            if (obstacle.contains(x, y) && obstacle.destroysRobot()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Fires a shot from the given robot in its current direction
     */
    public String fireShot(Robot shooter) {
        if (shooter.isDestroyed() || shooter.getShots() <= 0) {
            return "Cannot fire";
        }

        int startX = shooter.getPosition().getX();
        int startY = shooter.getPosition().getY();
        Direction direction = shooter.getCurrentDirection();
        int distance = shooter.getShotDistance();

        int dx = 0, dy = 0;
        switch (direction) {
            case NORTH: dy = 1; break;
            case SOUTH: dy = -1; break;
            case EAST: dx = 1; break;
            case WEST: dx = -1; break;
        }

        // Check each position along the shot path
        for (int step = 1; step <= distance; step++) {
            int checkX = startX + (dx * step);
            int checkY = startY + (dy * step);

            // Check if shot goes out of bounds
            if (checkX < -width / 2 || checkX > width / 2 || checkY < -height / 2 || checkY > height / 2) {
                break;
            }

            // Check if shot hits an obstacle
            for (Obstacle obstacle : obstacles) {
                if (obstacle.contains(checkX, checkY)) {
                    return "Hit " + obstacle.getType().name().toLowerCase() + " at (" + checkX + "," + checkY + ")";
                }
            }

            // Check if shot hits another robot
            for (Robot target : robots.values()) {
                if (!target.getName().equals(shooter.getName()) &&
                        target.getPosition().getX() == checkX &&
                        target.getPosition().getY() == checkY) {

                    boolean survived = target.takeDamage();
                    if (survived) {
                        return "Hit robot " + target.getName() + " - shield reduced to " + target.getShieldStrength();
                    } else {
                        // Remove destroyed robot from the world
                        robots.remove(target.getName());
                        return "Destroyed robot " + target.getName();
                    }
                }
            }
        }

        return "Miss";
    }

    /**
     * Updates all robots' reload and repair timers
     */
    public void updateRobotTimers() {
        for (Robot robot : robots.values()) {
            robot.checkReloadComplete(this);
            robot.checkRepairComplete(this);
        }
    }

    public String dump() {
        StringBuilder result = new StringBuilder();
        result.append("World Configuration:\n");
        result.append("  Size: ").append(width).append("x").append(height).append("\n");
        result.append("  Max Shield Strength: ").append(maxShieldStrength).append("\n");
        result.append("  Reload Time: ").append(reloadTime).append("s\n");
        result.append("  Repair Time: ").append(repairTime).append("s\n");
        result.append("\nRobot Types Available:\n");
        for (RobotType type : RobotType.values()) {
            result.append("  ").append(type).append("\n");
        }
        result.append("\nObstacles (").append(obstacles.size()).append("):\n");
        for (Obstacle obstacle : obstacles) {
            result.append("  ").append(obstacle).append("\n");
        }
        result.append("\nRobots (").append(robots.size()).append("):\n");
        for (Robot robot : robots.values()) {
            result.append("  ").append(robot).append("\n");
        }
        result.append("\nRaw Configuration:\n");
        result.append(config.toJsonString());
        return result.toString();
    }

    public List<String> look(Robot robot) {
        List<String> visibleObjects = new ArrayList<>();
        int robotX = robot.getPosition().getX();
        int robotY = robot.getPosition().getY();
        int visibility = robot.getVisibility(); // Use robot's specific visibility

        checkDirection(visibleObjects, robotX, robotY, 0, 1, "NORTH", robot, visibility);
        checkDirection(visibleObjects, robotX, robotY, 0, -1, "SOUTH", robot, visibility);
        checkDirection(visibleObjects, robotX, robotY, 1, 0, "EAST", robot, visibility);
        checkDirection(visibleObjects, robotX, robotY, -1, 0, "WEST", robot, visibility);

        return visibleObjects;
    }

    private void checkDirection(List<String> visibleObjects, int robotX, int robotY,
                                int dx, int dy, String direction, Robot currentRobot, int maxVisibility) {
        for (int distance = 1; distance <= maxVisibility; distance++) {
            int checkX = robotX + (dx * distance);
            int checkY = robotY + (dy * distance);

            if (checkX < -width / 2 || checkX > width / 2 || checkY < -height / 2 || checkY > height / 2) {
                visibleObjects.add("Edge of the world " + distance + " steps " + direction);
                break;
            }

            boolean blocked = false;

            // Check for obstacles
            for (Obstacle obstacle : obstacles) {
                if (obstacle.contains(checkX, checkY)) {
                    visibleObjects.add(obstacle.getType().name() + " at position (" +
                            checkX + "," + checkY + ") " + distance + " steps " + direction);

                    // Only mountains block vision completely
                    if (obstacle.blocksVision()) {
                        blocked = true;
                    }
                    break;
                }
            }

            if (blocked) break;

            // Check for other robots
            for (Robot otherRobot : robots.values()) {
                if (otherRobot.getName().equals(currentRobot.getName())) continue;

                if (otherRobot.getPosition().getX() == checkX &&
                        otherRobot.getPosition().getY() == checkY) {
                    String robotInfo = "Robot " + otherRobot.getName() + " (" + otherRobot.getRobotType().getDisplayName() + 
                                     ") at position (" + checkX + "," + checkY + ") " + distance + " steps " + direction;
                    if (otherRobot.isDestroyed()) {
                        robotInfo += " (DESTROYED)";
                    }
                    visibleObjects.add(robotInfo);
                    blocked = true;
                    break;
                }
            }

            if (blocked) break;
        }
    }

    public boolean removeRobot(String name) {
        return robots.remove(name) != null;
    }

    public void removeDestroyedRobots() {
        robots.entrySet().removeIf(entry -> entry.getValue().isDestroyed());
    }
}
