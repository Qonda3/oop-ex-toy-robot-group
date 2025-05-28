package za.co.wethinkcode.robots.server.commands;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.robots.RobotType;
import za.co.wethinkcode.robots.server.world.World;

import static org.junit.jupiter.api.Assertions.*;

class QuitCommandTest {
    private QuitCommand quitCommand;
    private World world;
    private Robot robot;

    @BeforeEach
    void setUp() {
        quitCommand = new QuitCommand();
        world = new World();
        robot = new Robot("TestBot", RobotType.SCOUT, 0, 0);
    }

    @Test
    void testQuitCommandCreation() {
        assertNotNull(quitCommand);
        assertTrue(quitCommand instanceof Command);
    }

    @Test
    void testExecute() {
        String result = quitCommand.execute(world, robot);
        assertNotNull(result);
        assertTrue(result.contains("Goodbye!"));
        assertTrue(result.contains("\"result\":\"OK\""));
    }

    @Test
    void testExecuteWithNullRobot() {
        String result = quitCommand.execute(world, null);
        assertNotNull(result);
        assertTrue(result.contains("Goodbye!"));
    }

    @Test
    void testExecuteWithNullWorld() {
        String result = quitCommand.execute(null, robot);
        assertNotNull(result);
        assertTrue(result.contains("Goodbye!"));
    }
}
