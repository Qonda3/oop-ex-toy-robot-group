package za.co.wethinkcode.robots.server.world;

/**
 * Enum representing different types of obstacles in the world.
 */
public enum ObstacleType {
    MOUNTAIN,       // Blocks movement and vision
    LAKE,           // Blocks movement but not vision
    BOTTOMLESS_PIT  // Destroys robots that enter
}
