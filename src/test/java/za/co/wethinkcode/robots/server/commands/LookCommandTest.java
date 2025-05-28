package za.co.wethinkcode.robots.server.commands;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.robots.RobotType;
import za.co.wethinkcode.robots.server.world.World;

import static org.junit.jupiter.api.Assertions.*;

class LookCommandTest {
    private LookCommand lookCommand;
    private World world;
    private Robot robot;

    @BeforeEach
    void setUp() {
        lookCommand = new LookCommand();
        world = new World();
        robot = new Robot("TestBot", RobotType.SCOUT, 0, 0);
    }

    @Test
    void testLookCommandCreation() {
        assertNotNull(lookCommand);
        assertTrue(lookCommand instanceof Command);
    }

    @Test
    void testExecuteWithValidRobot() {
        String result = lookCommand.execute(world, robot);
        assertNotNull(result);
        assertTrue(result.contains("\"result\":\"OK\""));
        assertTrue(result.contains("objects"));
    }

    @Test
    void testExecuteReturnsJsonFormat() {
        String result = lookCommand.execute(world, robot);
        assertNotNull(result);
        assertTrue(result.startsWith("{"));
        assertTrue(result.endsWith("}"));
    }

    @Test
    void testExecuteWithNullRobot() {
        assertThrows(NullPointerException.class, () -> {
            lookCommand.execute(world, null);
        });
    }

    @Test
    void testExecuteWithNullWorld() {
        assertThrows(NullPointerException.class, () -> {
            lookCommand.execute(null, robot);
        });
    }
}
