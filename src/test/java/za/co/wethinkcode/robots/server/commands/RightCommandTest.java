package za.co.wethinkcode.robots.server.commands;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.robots.RobotType;
import za.co.wethinkcode.robots.server.world.World;
import za.co.wethinkcode.robots.server.basic.Direction;

import static org.junit.jupiter.api.Assertions.*;

class RightCommandTest {
    private RightCommand rightCommand;
    private World world;
    private Robot robot;

    @BeforeEach
    void setUp() {
        rightCommand = new RightCommand();
        world = new World();
        robot = new Robot("TestBot", RobotType.SCOUT, 0, 0);
    }

    @Test
    void testRightCommandCreation() {
        assertNotNull(rightCommand);
        assertTrue(rightCommand instanceof Command);
    }

    @Test
    void testExecuteTurnRightFromNorth() {
        robot.setDirection(Direction.NORTH);
        String result = rightCommand.execute(world, robot);
        
        assertNotNull(result);
        assertTrue(result.contains("\"result\":\"OK\""));
        assertEquals(Direction.EAST, robot.getCurrentDirection());
    }

    @Test
    void testExecuteWithDestroyedRobot() {
        // Destroy robot by calling takeDamage multiple times
        while (robot.takeDamage()) {
            // Keep taking damage until robot is destroyed
        }
        
        String result = rightCommand.execute(world, robot);
        
        assertNotNull(result);
        assertTrue(result.contains("Robot is destroyed"));
    }

    @Test
    void testExecuteWithNullRobot() {
        assertThrows(NullPointerException.class, () -> {
            rightCommand.execute(world, null);
        });
    }
}
