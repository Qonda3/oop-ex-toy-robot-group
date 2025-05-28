package za.co.wethinkcode.robots.server;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * TDD Story Chapter 2: "Birth of the Warriors"
 *
 * After defining robot types, we needed to test robot creation and behavior.
 * These tests drove the implementation of the Robot class.
 */
class RobotTest {

    private World world;

    @BeforeEach
    void setUp() {
        world = new World(20, 20);
    }

    @Test
    @DisplayName("Story: Creating a Sniper - Precision incarnate")
    void testCreateSniperRobot() {
        // Given: We want to create a sniper robot
        // When: We create a sniper named "Hawkeye"
        Robot sniper = new Robot("Hawkeye", RobotType.SNIPER, 0, 0);

        // Then: It should have sniper characteristics
        assertEquals("Hawkeye", sniper.getName());
        assertEquals(RobotType.SNIPER, sniper.getRobotType());
        assertEquals(5, sniper.getShotDistance());
        assertEquals(1, sniper.getMaxShots());
        assertEquals(3, sniper.getMaxShieldStrength());
        assertEquals(8, sniper.getVisibility());
        assertEquals(new Position(0, 0).getX(), sniper.getPosition().getX());
        assertEquals(new Position(0, 0).getY(), sniper.getPosition().getY());
    }

