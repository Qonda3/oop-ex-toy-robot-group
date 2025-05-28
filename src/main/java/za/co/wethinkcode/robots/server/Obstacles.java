package za.co.wethinkcode.robots.server;

/**
 * The Obstacles class represents an obstacle in the robot simulation world.
 * Each obstacle has a position (x, y) and a fixed size.
 */
public class Obstacles {
    private final int x;
    private final int y;
    private final int size;

    /**
     * Constructs a new Obstacle with the given position and size.
     *
     * @param x the x-coordinate of the obstacle.
     * @param y the y-coordinate of the obstacle.
     * @param size the size (e.g. width or radius) of the obstacle.
     */
    public Obstacles(int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.size = size;
    }

    /**
     * Returns the x-coordinate of the obstacle.
     *
     * @return the x value.
     */
    public int getX() {
        return x;
    }

    /**
     * Returns the y-coordinate of the obstacle.
     *
     * @return the y value.
     */
    public int getY() {
        return y;
    }

    /**
     * Returns the size of the obstacle.
     *
     * @return the size value.
     */
    public int getSize() {
        return size;
    }

    /**
     * Returns a string representation of the obstacle.
     *
     * @return a string showing the obstacle's position.
     */
    @Override
    public String toString() {
        return "Obstacles{" + "position=" + x + ":" + y + "}";
    }
}
