package za.co.wethinkcode.robots.server;

public class Robot {
    private final String name;
    private int x;
    private int y;
    private Direction direction;

    public enum Direction {
        NORTH, EAST, SOUTH, WEST
    }

    public Robot(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.direction = Direction.NORTH; // Default direction
    }
}
