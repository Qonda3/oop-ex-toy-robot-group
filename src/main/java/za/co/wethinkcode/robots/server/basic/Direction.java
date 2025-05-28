package za.co.wethinkcode.robots.server.basic;

/**
 * Represents the four cardinal directions a robot can face.
 */
public enum Direction {
    NORTH, SOUTH, EAST, WEST;

    /**
     * Returns the opposite direction.
     */
    public Direction opposite() {
        switch (this) {
            case NORTH: return SOUTH;
            case SOUTH: return NORTH;
            case EAST: return WEST;
            case WEST: return EAST;
            default: return NORTH;
        }
    }
}
