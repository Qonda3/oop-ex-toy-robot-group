package za.co.wethinkcode.robots.server.world;

/**
 * Represents a rectangular obstacle in the world.
 */
public class Obstacle {
    private final int topLeftX;
    private final int topLeftY;
    private final int bottomRightX;
    private final int bottomRightY;
    private final ObstacleType type;

    public Obstacle(int topLeftX, int topLeftY, int bottomRightX, int bottomRightY, ObstacleType type) {
        this.topLeftX = Math.min(topLeftX, bottomRightX);
        this.topLeftY = Math.max(topLeftY, bottomRightY);
        this.bottomRightX = Math.max(topLeftX, bottomRightX);
        this.bottomRightY = Math.min(topLeftY, bottomRightY);
        this.type = type;
    }

    // Legacy constructor for backward compatibility
    public Obstacle(int centerX, int centerY, int size) {
        this(centerX - size/2, centerY + size/2, centerX + size/2, centerY - size/2, ObstacleType.MOUNTAIN);
    }

    // Legacy methods for backward compatibility
    public int getX() {
        return (topLeftX + bottomRightX) / 2;
    }

    public int getY() {
        return (topLeftY + bottomRightY) / 2;
    }

    public int getSize() {
        return Math.max(bottomRightX - topLeftX, topLeftY - bottomRightY);
    }

    // New methods
    public int getTopLeftX() { return topLeftX; }
    public int getTopLeftY() { return topLeftY; }
    public int getBottomRightX() { return bottomRightX; }
    public int getBottomRightY() { return bottomRightY; }
    public ObstacleType getType() { return type; }

    public boolean contains(int x, int y) {
        return x >= topLeftX && x <= bottomRightX && y >= bottomRightY && y <= topLeftY;
    }

    public boolean overlaps(Obstacle other) {
        return !(this.bottomRightX < other.topLeftX ||
                this.topLeftX > other.bottomRightX ||
                this.topLeftY < other.bottomRightY ||
                this.bottomRightY > other.topLeftY);
    }

    public boolean blocksMovement() {
        return type == ObstacleType.MOUNTAIN || type == ObstacleType.LAKE;
    }

    public boolean blocksVision() {
        return type == ObstacleType.MOUNTAIN;
    }

    public boolean destroysRobot() {
        return type == ObstacleType.BOTTOMLESS_PIT;
    }

    @Override
    public String toString() {
        return type + " obstacle from (" + topLeftX + "," + topLeftY + ") to (" + bottomRightX + "," + bottomRightY + ")";
    }
}
