package za.co.wethinkcode.robots.server.commands;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.robots.RobotType;
import za.co.wethinkcode.robots.server.world.World;

import static org.junit.jupiter.api.Assertions.*;

class RobotsCommandTest {
    private RobotsCommand robotsCommand;
    private World world;
    private Robot robot;

    @BeforeEach
    void setUp() {
        robotsCommand = new RobotsCommand();
        world = new World();
        robot = new Robot("TestBot", RobotType.SCOUT, 0, 0);
    }

    @Test
    void testRobotsCommandCreation() {
        assertNotNull(robotsCommand);
        assertTrue(robotsCommand instanceof Command);
    }

    @Test
    void testExecuteWithNoRobots() {
        String result = robotsCommand.execute(world, robot);
        assertNotNull(result);
        assertTrue(result.contains("Robots in the world:"));
        assertTrue(result.contains("None"));
    }

    @Test
    void testExecuteWithRobots() {
        world.addRobot(robot);
        String result = robotsCommand.execute(world, robot);
        assertNotNull(result);
        assertTrue(result.contains("Robots in the world:"));
        assertTrue(result.contains("TestBot"));
    }

    @Test
    void testExecuteWithMultipleRobots() {
        Robot robot2 = new Robot("TestBot2", RobotType.TANK, 1, 1);
        world.addRobot(robot);
        world.addRobot(robot2);
        
        String result = robotsCommand.execute(world, robot);
        assertNotNull(result);
        assertTrue(result.contains("TestBot"));
        assertTrue(result.contains("TestBot2"));
    }

    @Test
    void testExecuteWithNullWorld() {
        assertThrows(NullPointerException.class, () -> {
            robotsCommand.execute(null, robot);
        });
    }
}
