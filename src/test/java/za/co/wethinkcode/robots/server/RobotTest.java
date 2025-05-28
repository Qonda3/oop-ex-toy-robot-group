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

    @Test
    @DisplayName("Story: Creating a Tank - Unstoppable force")
    void testCreateTankRobot() {
        // Given: We want to create a tank robot
        // When: We create a tank named "Bulldozer"
        Robot tank = new Robot("Bulldozer", RobotType.TANK, 5, 5);

        // Then: It should have tank characteristics
        assertEquals("Bulldozer", tank.getName());
        assertEquals(RobotType.TANK, tank.getRobotType());
        assertEquals(2, tank.getShotDistance());
        assertEquals(5, tank.getMaxShots());
        assertEquals(8, tank.getMaxShieldStrength());
        assertEquals(5, tank.getVisibility());
    }

    @Test
    @DisplayName("Story: The First Battle - Robot takes damage")
    void testRobotTakesDamage() {
        // Given: A scout robot with full shields
        Robot scout = new Robot("Explorer", RobotType.SCOUT, 0, 0);
        assertEquals(5, scout.getShieldStrength());
        assertFalse(scout.isDestroyed());

        // When: The robot takes damage
        boolean survived = scout.takeDamage();

        // Then: Shield should be reduced but robot survives
        assertTrue(survived);
        assertEquals(4, scout.getShieldStrength());
        assertFalse(scout.isDestroyed());
    }

    @Test
    @DisplayName("Story: The Final Stand - Robot destruction")
    void testRobotDestruction() {
        // Given: A damaged sniper with only 1 shield point
        Robot sniper = new Robot("LastStand", RobotType.SNIPER, 0, 0);
        // Damage it until 1 shield remains
        sniper.takeDamage(); // 3 -> 2
        sniper.takeDamage(); // 2 -> 1
        assertEquals(1, sniper.getShieldStrength());

        // When: The robot takes final damage
        boolean survived = sniper.takeDamage();

        // Then: Robot should be destroyed
        assertFalse(survived);
        assertEquals(0, sniper.getShieldStrength());
        assertTrue(sniper.isDestroyed());
    }

    @Test
    @DisplayName("Story: The Marksman - Robot firing mechanics")
    void testRobotFiring() {
        // Given: A tank with full ammunition
        Robot tank = new Robot("Artillery", RobotType.TANK, 0, 0);
        assertEquals(5, tank.getShots());

        // When: The robot fires
        boolean canFire = tank.fire();

        // Then: Shot should be successful and ammo reduced
        assertTrue(canFire);
        assertEquals(4, tank.getShots());
    }

    @Test
    @DisplayName("Story: Out of Ammo - Empty weapon")
    void testRobotOutOfAmmo() {
        // Given: A sniper with no ammunition
        Robot sniper = new Robot("Empty", RobotType.SNIPER, 0, 0);
        sniper.fire(); // Use the only shot
        assertEquals(0, sniper.getShots());

        // When: The robot tries to fire
        boolean canFire = sniper.fire();

        // Then: Shot should fail
        assertFalse(canFire);
        assertEquals(0, sniper.getShots());
    }

    @Test
    @DisplayName("Story: The Journey - Robot movement")
    void testRobotMovement() {
        // Given: A scout at origin facing north
        Robot scout = new Robot("Wanderer", RobotType.SCOUT, 0, 0);
        assertEquals(Direction.NORTH, scout.getCurrentDirection());

        // When: The robot moves forward 3 steps
        boolean moved = scout.updatePosition(3, world);

        // Then: Robot should be at new position
        assertTrue(moved);
        assertEquals(0, scout.getPosition().getX());
        assertEquals(3, scout.getPosition().getY());
    }

    @Test
    @DisplayName("Story: The Repair Shop - Robot shield repair")
    void testRobotRepair() {
        // Given: A damaged tank
        Robot tank = new Robot("Wounded", RobotType.TANK, 0, 0);
        tank.takeDamage(); // 8 -> 7
        tank.takeDamage(); // 7 -> 6
        assertEquals(6, tank.getShieldStrength());

        // When: The robot repairs its shield
        tank.repairShield();

        // Then: Shield should be fully restored
        assertEquals(8, tank.getShieldStrength());
    }
}

