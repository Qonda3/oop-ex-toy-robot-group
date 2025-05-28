package za.co.wethinkcode.robots.server.commands;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.robots.RobotType;
import za.co.wethinkcode.robots.server.world.World;
import za.co.wethinkcode.robots.server.basic.Direction;

import static org.junit.jupiter.api.Assertions.*;

class LeftCommandTest {
    private LeftCommand leftCommand;
    private World world;
    private Robot robot;

    @BeforeEach
    void setUp() {
        leftCommand = new LeftCommand();
        world = new World();
        robot = new Robot("TestBot", RobotType.SCOUT, 0, 0);
    }

    @Test
    void testLeftCommandCreation() {
        assertNotNull(leftCommand);
        assertTrue(leftCommand instanceof Command);
    }

    @Test
    void testExecuteTurnLeftFromNorth() {
        robot.setDirection(Direction.NORTH);
        String result = leftCommand.execute(world, robot);
        
        assertNotNull(result);
        assertTrue(result.contains("\"result\":\"OK\""));
        assertEquals(Direction.WEST, robot.getCurrentDirection());
    }

    @Test
    void testExecuteWithDestroyedRobot() {
        // Destroy robot by calling takeDamage multiple times
        while (robot.takeDamage()) {
            // Keep taking damage until robot is destroyed
        }
        
        String result = leftCommand.execute(world, robot);
        
        assertNotNull(result);
        assertTrue(result.contains("Robot is destroyed"));
    }

    @Test
    void testExecuteWithNullRobot() {
        assertThrows(NullPointerException.class, () -> {
            leftCommand.execute(world, null);
        });
    }
}
