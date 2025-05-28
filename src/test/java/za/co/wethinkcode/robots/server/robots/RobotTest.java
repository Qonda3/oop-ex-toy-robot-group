package za.co.wethinkcode.robots.server.robots;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import za.co.wethinkcode.robots.server.basic.Direction;
import za.co.wethinkcode.robots.server.basic.Position;
import za.co.wethinkcode.robots.server.world.World;

import static org.junit.jupiter.api.Assertions.*;

class RobotTest {
    private Robot robot;
    private World world;

    @BeforeEach
    void setUp() {
        world = new World();
        robot = new Robot("TestBot", RobotType.SCOUT, 0, 0);
    }

    @Test
    void testRobotCreation() {
        assertNotNull(robot);
        assertEquals("TestBot", robot.getName());
        assertEquals(RobotType.SCOUT, robot.getRobotType());
        assertEquals(0, robot.getPosition().getX());
        assertEquals(0, robot.getPosition().getY());
        assertEquals(Direction.NORTH, robot.getCurrentDirection());
    }

    @Test
    void testSetDirection() {
        robot.setDirection(Direction.EAST);
        assertEquals(Direction.EAST, robot.getCurrentDirection());
    }

    @Test
    void testUpdatePosition() {
        assertTrue(robot.updatePosition(5, world));
        assertEquals(5, robot.getPosition().getY()); // Moving north
    }

    @Test
    void testFire() {
        int initialShots = robot.getShots();
        assertTrue(robot.fire());
        assertEquals(initialShots - 1, robot.getShots());
    }

    @Test
    void testReload() {
        robot.fire(); // Use one shot
        int shotsAfterFiring = robot.getShots();
        robot.reload();
        assertEquals(robot.getMaxShots(), robot.getShots());
    }

    @Test
    void testTakeDamage() {
        int initialShield = robot.getShieldStrength();
        assertTrue(robot.takeDamage());
        assertEquals(initialShield - 1, robot.getShieldStrength());
    }

    @Test
    void testRepairShield() {
        robot.takeDamage(); // Damage shield
        int damagedShield = robot.getShieldStrength();
        robot.repairShield();
        assertEquals(robot.getMaxShieldStrength(), robot.getShieldStrength());
    }

    @Test
    void testReloadingState() {
        assertFalse(robot.isReloading());
        robot.setReloading(true);
        assertTrue(robot.isReloading());
    }

    @Test
    void testRepairingState() {
        assertFalse(robot.isRepairing());
        robot.setRepairing(true);
        assertTrue(robot.isRepairing());
    }

    @Test
    void testIsActive() {
        assertTrue(robot.isActive()); // Not destroyed, not reloading, not repairing
        
        robot.setReloading(true);
        assertFalse(robot.isActive());
    }

    @Test
    void testGetState() {
        Object state = robot.getState();
        assertNotNull(state);
    }

    @Test
    void testToString() {
        String robotString = robot.toString();
        assertNotNull(robotString);
        assertTrue(robotString.contains("TestBot"));
    }

    @Test
    void testUpdateHistory() {
        robot.updateHistory("forward 5");
        assertTrue(robot.getHistory().contains("forward 5"));
    }
}
