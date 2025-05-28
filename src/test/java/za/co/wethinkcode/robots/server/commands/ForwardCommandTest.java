package za.co.wethinkcode.robots.server.commands;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.robots.RobotType;
import za.co.wethinkcode.robots.server.world.World;

import static org.junit.jupiter.api.Assertions.*;

class ForwardCommandTest {
    private World world;
    private Robot robot;

    @BeforeEach
    void setUp() {
        world = new World();
        robot = new Robot("TestBot", RobotType.SCOUT, 0, 0);
    }

    @Test
    void testForwardCommandCreation() {
        ForwardCommand forwardCommand = new ForwardCommand(5);
        assertNotNull(forwardCommand);
        assertTrue(forwardCommand instanceof Command);
    }

    @Test
    void testExecuteWithValidSteps() {
        ForwardCommand forwardCommand = new ForwardCommand(3);
        String result = forwardCommand.execute(world, robot);
        
        assertNotNull(result);
        assertTrue(result.contains("\"result\":\"OK\""));
    }

    @Test
    void testExecuteWithDestroyedRobot() {
        // Destroy robot by calling takeDamage multiple times
        while (robot.takeDamage()) {
            // Keep taking damage until robot is destroyed
        }
        
        ForwardCommand forwardCommand = new ForwardCommand(3);
        String result = forwardCommand.execute(world, robot);
        
        assertNotNull(result);
        assertTrue(result.contains("Robot is destroyed"));
    }

    @Test
    void testExecuteWithNullRobot() {
        ForwardCommand forwardCommand = new ForwardCommand(3);
        assertThrows(NullPointerException.class, () -> {
            forwardCommand.execute(world, null);
        });
    }
}
