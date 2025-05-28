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
    @Test
    @DisplayName("Story: The Lake - Movement barrier with clear view")
    void testLakeObstacle() {
        // Given: A lake obstacle
        Obstacle lake = new Obstacle(2, 8, 4, 6, ObstacleType.LAKE);

        // When & Then: Lake should block movement but not vision
        assertTrue(lake.blocksMovement());
        assertFalse(lake.blocksVision());
        assertFalse(lake.destroysRobot());
        assertEquals(ObstacleType.LAKE, lake.getType());
    }


    @Test
    @DisplayName("Story: The Abyss - Deadly bottomless pit")
    void testBottomlessPitObstacle() {
        // Given: A bottomless pit obstacle
        Obstacle pit = new Obstacle(7, 2, 9, 0, ObstacleType.BOTTOMLESS_PIT);

        // When & Then: Pit should destroy robots but not block vision
        assertFalse(pit.blocksMovement()); // Robots can enter but die
        assertFalse(pit.blocksVision());
        assertTrue(pit.destroysRobot());
        assertEquals(ObstacleType.BOTTOMLESS_PIT, pit.getType());
    }

    @Test
    @DisplayName("Story: The Collision - Obstacle position checking")
    void testObstacleContains() {
        // Given: A rectangular obstacle from (-5,5) to (-3,3)
        Obstacle obstacle = new Obstacle(-5, 5, -3, 3, ObstacleType.MOUNTAIN);

        // When & Then: Points inside should be contained
        assertTrue(obstacle.contains(-4, 4));
        assertTrue(obstacle.contains(-5, 5)); // Top-left corner
        assertTrue(obstacle.contains(-3, 3)); // Bottom-right corner

        // And points outside should not be contained
        assertFalse(obstacle.contains(-6, 4)); // Too far left
        assertFalse(obstacle.contains(-4, 6)); // Too far up
        assertFalse(obstacle.contains(-2, 4)); // Too far right
        assertFalse(obstacle.contains(-4, 2)); // Too far down
    }

    @Test
    @DisplayName("Story: The Overlap - Obstacle collision detection")
    void testObstacleOverlap() {
        // Given: Two obstacles
        Obstacle first = new Obstacle(-5, 5, -3, 3, ObstacleType.MOUNTAIN);
        Obstacle overlapping = new Obstacle(-4, 4, -2, 2, ObstacleType.LAKE);
        Obstacle separate = new Obstacle(1, 5, 3, 3, ObstacleType.MOUNTAIN);

        // When & Then: Overlapping obstacles should be detected
        assertTrue(first.overlaps(overlapping));
        assertTrue(overlapping.overlaps(first));

        // And separate obstacles should not overlap
        assertFalse(first.overlaps(separate));
        assertFalse(separate.overlaps(first));
    }
}

