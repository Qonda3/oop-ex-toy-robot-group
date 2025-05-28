package za.co.wethinkcode.robots.server.commands;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.robots.RobotType;
import za.co.wethinkcode.robots.server.world.World;

import static org.junit.jupiter.api.Assertions.*;

class BackCommandTest {
    private World world;
    private Robot robot;

    @BeforeEach
    void setUp() {
        world = new World();
        robot = new Robot("TestBot", RobotType.SCOUT, 0, 0);
    }

    @Test
    void testBackCommandCreation() {
        BackCommand backCommand = new BackCommand(5);
        assertNotNull(backCommand);
        assertTrue(backCommand instanceof Command);
    }

    @Test
    void testExecuteWithValidSteps() {
        BackCommand backCommand = new BackCommand(3);
        String result = backCommand.execute(world, robot);
        
        assertNotNull(result);
        assertTrue(result.contains("\"result\":\"OK\""));
    }

    @Test
    void testExecuteWithZeroSteps() {
        BackCommand backCommand = new BackCommand(0);
        String result = backCommand.execute(world, robot);
        
        assertNotNull(result);
        assertTrue(result.contains("\"result\":\"OK\""));
    }

    @Test
    void testExecuteWithDestroyedRobot() {
        // Destroy robot by calling takeDamage multiple times
        while (robot.takeDamage()) {
            // Keep taking damage until robot is destroyed
        }
        
        BackCommand backCommand = new BackCommand(3);
        String result = backCommand.execute(world, robot);
        
        assertNotNull(result);
        assertTrue(result.contains("Robot is destroyed"));
    }

    @Test
    void testExecuteWithNullRobot() {
        BackCommand backCommand = new BackCommand(3);
        assertThrows(NullPointerException.class, () -> {
            backCommand.execute(world, null);
        });
    }
}
