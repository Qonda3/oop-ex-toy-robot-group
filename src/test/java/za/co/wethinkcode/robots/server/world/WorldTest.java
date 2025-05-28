package za.co.wethinkcode.robots.server.world;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.robots.RobotType;
import za.co.wethinkcode.robots.server.basic.Direction;
import za.co.wethinkcode.robots.server.basic.Position;

import static org.junit.jupiter.api.Assertions.*;

class WorldTest {
    private World world;
    private Robot robot;

    @BeforeEach
    void setUp() {
        world = new World();
        robot = new Robot("TestBot", RobotType.SCOUT, 0, 0);
    }

    @Test
    void testWorldCreation() {
        assertNotNull(world);
        assertTrue(world.getWidth() > 0);
        assertTrue(world.getHeight() > 0);
    }

    @Test
    void testAddRobot() {
        assertTrue(world.addRobot(robot));
        assertEquals(robot, world.getRobot("TestBot"));
    }

    @Test
    void testAddDuplicateRobot() {
        world.addRobot(robot);
        Robot duplicate = new Robot("TestBot", RobotType.TANK, 10, 10);
        assertFalse(world.addRobot(duplicate));
    }

    @Test
    void testGetRobotNames() {
        world.addRobot(robot);
        Robot robot2 = new Robot("TestBot2", RobotType.TANK, 10, 10);
        world.addRobot(robot2);
        
        assertEquals(2, world.getRobotNames().size());
        assertTrue(world.getRobotNames().contains("TestBot"));
        assertTrue(world.getRobotNames().contains("TestBot2"));
    }

    @Test
    void testIsValidPosition() {
        assertTrue(world.isValidPosition(0, 0));
        assertTrue(world.isValidPosition(100, 100));
        assertFalse(world.isValidPosition(1000, 1000)); // Outside boundaries
    }

    @Test
    void testAddObstacle() {
        Obstacle obstacle = new Obstacle(-10, -10, 10, 10, ObstacleType.MOUNTAIN);
        assertTrue(world.addObstacle(obstacle));
        assertEquals(1, world.getObstacles().size());
    }

    @Test
    void testFireShot() {
        world.addRobot(robot);
        String result = world.fireShot(robot);
        assertNotNull(result);
    }

    @Test
    void testUpdateRobotTimers() {
        world.addRobot(robot);
        robot.setReloading(true);
        world.updateRobotTimers();
        // Just testing that it doesn't throw exceptions
        assertNotNull(robot);
    }

    @Test
    void testRemoveRobot() {
        world.addRobot(robot);
        assertTrue(world.removeRobot("TestBot"));
        assertNull(world.getRobot("TestBot"));
    }

    @Test
    void testRemoveNonExistentRobot() {
        assertFalse(world.removeRobot("NonExistent"));
    }

    @Test
    void testLook() {
        world.addRobot(robot);
        assertNotNull(world.look(robot));
    }

    @Test
    void testDump() {
        String dump = world.dump();
        assertNotNull(dump);
        assertTrue(dump.contains("World Configuration"));
    }

    @Test
    void testCheckBottomlessPit() {
        // Test with no obstacles
        assertFalse(world.checkBottomlessPit(0, 0));
    }

    @Test
    void testRemoveDestroyedRobots() {
        world.addRobot(robot);
        // Destroy the robot
        while (robot.getShieldStrength() > 0) {
            robot.takeDamage();
        }
        world.removeDestroyedRobots();
        assertNull(world.getRobot("TestBot"));
    }

    @Test
    void testGettersAndSetters() {
        int maxShield = world.getMaxShieldStrength();
        int reloadTime = world.getReloadTime();
        int repairTime = world.getRepairTime();
        
        world.setMaxShieldStrength(maxShield + 5);
        world.setReloadTime(reloadTime + 1);
        world.setRepairTime(repairTime + 1);

        assertEquals(maxShield + 5, world.getMaxShieldStrength());
        assertEquals(reloadTime + 1, world.getReloadTime());
        assertEquals(repairTime + 1, world.getRepairTime());
    }
}
