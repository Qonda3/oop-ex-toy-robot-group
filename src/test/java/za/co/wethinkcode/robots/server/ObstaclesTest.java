package za.co.wethinkcode.robots.server;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * TDD Story Chapter 6: "The Hazards"
 *
 * Our world needed obstacles to make it challenging.
 * These tests drove the implementation of different obstacle types.
 */
class ObstacleTest {

    @Test
    @DisplayName("Story: The Mountain - Impassable barrier")
    void testMountainObstacle() {
        // Given: A mountain obstacle
        Obstacle mountain = new Obstacle(-5, 5, -3, 3, ObstacleType.MOUNTAIN);

        // When & Then: Mountain should block movement and vision
        assertTrue(mountain.blocksMovement());
        assertTrue(mountain.blocksVision());
        assertFalse(mountain.destroysRobot());
        assertEquals(ObstacleType.MOUNTAIN, mountain.getType());
    }

