package za.co.wethinkcode.robots.server.basic;
/**
 * Represents a 2D coordinate position with x and y values.
 */
public class Position {
    private final int x;
    private final int y;

    /**
     * Creates a new position at the given coordinates.
     */
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }
    /**
     * Gets the x coordinate.
     */
    public int getX() {
        return x;
    }
    /**
     * Gets the y coordinate.
     */

    public int getY() {
        return y;
    }
    public boolean isIn(Position topLeft, Position bottomRight) {
        boolean withinTop = this.y <= topLeft.getY();
        boolean withinBottom = this.y >= bottomRight.getY();
        boolean withinLeft = this.x >= topLeft.getX();
        boolean withinRight = this.x <= bottomRight.getX();
        return withinTop && withinBottom && withinLeft && withinRight;
    }
}
