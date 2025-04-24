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

    public String getName() {
        return name;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    @Override
    public String toString() {
        return "Robot{" +
                "name='" + name + '\'' +
                ", position=(" + x + "," + y + ")" +
                ", direction=" + direction +
                '}';
    }
}
