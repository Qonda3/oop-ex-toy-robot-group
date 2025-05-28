package za.co.wethinkcode.robots.server.commands;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.robots.RobotType;
import za.co.wethinkcode.robots.server.world.World;

import static org.junit.jupiter.api.Assertions.*;

class LaunchCommandTest {
    private World world;

    @BeforeEach
    void setUp() {
        world = new World();
    }

    @Test
    void testLaunchCommandCreationWithName() {
        LaunchCommand launchCommand = new LaunchCommand("TestBot");
        assertNotNull(launchCommand);
        assertTrue(launchCommand instanceof Command);
    }

    @Test
    void testLaunchCommandCreationWithNameAndType() {
        LaunchCommand launchCommand = new LaunchCommand("TestBot", "TANK");
        assertNotNull(launchCommand);
        assertTrue(launchCommand instanceof Command);
    }

    @Test
    void testExecuteWithValidRobotName() {
        LaunchCommand launchCommand = new LaunchCommand("TestBot");
        String result = launchCommand.execute(world, null);
        
        assertNotNull(result);
    }

    @Test
    void testExecuteWithValidRobotNameAndType() {
        LaunchCommand launchCommand = new LaunchCommand("TestBot", "SCOUT");
        String result = launchCommand.execute(world, null);
        
        assertNotNull(result);
    }
}
