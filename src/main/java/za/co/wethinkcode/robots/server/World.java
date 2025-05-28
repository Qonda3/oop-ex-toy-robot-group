package za.co.wethinkcode.robots.server;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class World {
    private final int width;
    private final int height;
    private final List<Obstacle> obstacles;
    private final ConcurrentMap<String, Robot> robots;

    // Hard-coded world size
    public static final int DEFAULT_WIDTH = 20;
    public static final int DEFAULT_HEIGHT = 20;
    public static final int MAX_VISIBILITY = 10;

    public World() {
        this(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }

    public World(int width, int height) {
        this.width = width;
        this.height = height;
        this.obstacles = new ArrayList<>();
        this.robots = new ConcurrentHashMap<>();

        // Add a hard-coded obstacle
        addObstacle(new Obstacle(0, 5, 1));
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void addObstacle(Obstacle obstacle) {
        obstacles.add(obstacle);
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

        // Check if position collides with any obstacle
        for (Obstacle obstacle : obstacles) {
            if (Math.abs(x - obstacle.getX()) < obstacle.getSize() &&
                    Math.abs(y - obstacle.getY()) < obstacle.getSize()) {
                System.out.println("DEBUG: Position (" + x + "," + y + ") collides with obstacle at (" +
                        obstacle.getX() + "," + obstacle.getY() + ")");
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

    public String dump() {
        StringBuilder result = new StringBuilder();
        result.append("World: ").append(width).append("x").append(height).append("\n");
        result.append("Obstacles: ").append(obstacles.size()).append("\n");
        for (Obstacle obstacle : obstacles) {
            result.append("  ").append(obstacle).append("\n");
        }
        result.append("Robots: ").append(robots.size()).append("\n");
        for (Robot robot : robots.values()) {
            result.append("  ").append(robot).append("\n");
        }
        return result.toString();
    }

    public List<String> look(Robot robot) {
        List<String> visibleObjects = new ArrayList<>();
        int robotX = robot.getPosition().getX();
        int robotY = robot.getPosition().getY();

        checkDirection(visibleObjects, robotX, robotY, 0, 1, "NORTH", robot);
        checkDirection(visibleObjects, robotX, robotY, 0, -1, "SOUTH", robot);
        checkDirection(visibleObjects, robotX, robotY, 1, 0, "EAST", robot);
        checkDirection(visibleObjects, robotX, robotY, -1, 0, "WEST", robot);

        return visibleObjects;
    }

    private void checkDirection(List<String> visibleObjects, int robotX, int robotY,
                                int dx, int dy, String direction, Robot currentRobot) {
        for (int distance = 1; distance <= MAX_VISIBILITY; distance++) {
            int checkX = robotX + (dx * distance);
            int checkY = robotY + (dy * distance);

            if (checkX < -width / 2 || checkX > width / 2 || checkY < -height / 2 || checkY > height / 2) {
                visibleObjects.add("Edge of the world " + distance + " steps " + direction);
                break;
            }

            boolean blocked = false;

            for (Obstacle obstacle : obstacles) {
                if (Math.abs(checkX - obstacle.getX()) < obstacle.getSize() &&
                        Math.abs(checkY - obstacle.getY()) < obstacle.getSize()) {
                    visibleObjects.add("Obstacle at position (" + obstacle.getX() + "," +
                            obstacle.getY() + ") " + distance + " steps " + direction);
                    blocked = true;
                    break;
                }
            }

            if (blocked) break;

            for (Robot otherRobot : robots.values()) {
                if (otherRobot.getName().equals(currentRobot.getName())) continue;

                if (otherRobot.getPosition().getX() == checkX &&
                        otherRobot.getPosition().getY() == checkY) {
                    visibleObjects.add("Robot " + otherRobot.getName() + " at position (" +
                            checkX + "," + checkY + ") " + distance + " steps " + direction);
                    blocked = true;
                    break;
                }
            }

            if (blocked) break;
        }
    }
}


