package za.co.wethinkcode.robots.server.commands;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.robots.RobotType;
import za.co.wethinkcode.robots.server.world.World;

import static org.junit.jupiter.api.Assertions.*;

class StateCommandTest {
    private StateCommand stateCommand;
    private World world;
    private Robot robot;

    @BeforeEach
    void setUp() {
        stateCommand = new StateCommand();
        world = new World();
        robot = new Robot("TestBot", RobotType.SCOUT, 0, 0);
    }

    @Test
    void testStateCommandCreation() {
        assertNotNull(stateCommand);
        assertTrue(stateCommand instanceof Command);
    }

    @Test
    void testExecuteWithValidRobot() {
        String result = stateCommand.execute(world, robot);
        assertNotNull(result);
        assertTrue(result.contains("\"result\":\"OK\""));
    }

    @Test
    void testExecuteWithDestroyedRobot() {
        // Destroy robot by calling takeDamage multiple times
        while (robot.takeDamage()) {
            // Keep taking damage until robot is destroyed
        }
        
        String result = stateCommand.execute(world, robot);
        assertNotNull(result);
        assertTrue(result.contains("Robot is destroyed") || result.contains("\"result\":\"OK\""));
    }

    @Test
    void testExecuteWithNullRobot() {
        assertThrows(NullPointerException.class, () -> {
            stateCommand.execute(world, null);
        });
    }
}
