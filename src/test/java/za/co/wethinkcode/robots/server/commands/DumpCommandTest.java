package za.co.wethinkcode.robots.server.commands;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.robots.RobotType;
import za.co.wethinkcode.robots.server.world.World;

import static org.junit.jupiter.api.Assertions.*;

class DumpCommandTest {
    private DumpCommand dumpCommand;
    private World world;
    private Robot robot;

    @BeforeEach
    void setUp() {
        dumpCommand = new DumpCommand();
        world = new World();
        robot = new Robot("TestBot", RobotType.SCOUT, 0, 0);
    }

    @Test
    void testDumpCommandCreation() {
        assertNotNull(dumpCommand);
        assertTrue(dumpCommand instanceof Command);
    }

    @Test
    void testExecute() {
        String result = dumpCommand.execute(world, robot);
        assertNotNull(result);
        // The result should contain world information
        assertTrue(result.length() > 0);
    }

    @Test
    void testExecuteWithNullRobot() {
        // Dump command should work even with null robot since it's a world command
        String result = dumpCommand.execute(world, null);
        assertNotNull(result);
    }

    @Test
    void testExecuteWithNullWorld() {
        assertThrows(NullPointerException.class, () -> {
            dumpCommand.execute(null, robot);
        });
    }
}
