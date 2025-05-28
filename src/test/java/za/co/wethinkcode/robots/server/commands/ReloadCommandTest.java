package za.co.wethinkcode.robots.server.commands;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.robots.RobotType;
import za.co.wethinkcode.robots.server.world.World;

import static org.junit.jupiter.api.Assertions.*;

class ReloadCommandTest {
    private ReloadCommand reloadCommand;
    private World world;
    private Robot robot;

    @BeforeEach
    void setUp() {
        reloadCommand = new ReloadCommand();
        world = new World();
        robot = new Robot("TestBot", RobotType.SCOUT, 0, 0);
        world.addRobot(robot);
    }

    @Test
    void testReloadCommandCreation() {
        assertNotNull(reloadCommand);
        assertTrue(reloadCommand instanceof Command);
    }

    @Test
    void testExecuteWithValidRobot() {
        // Use some shots first
        robot.fire();
        String result = reloadCommand.execute(world, robot);
        assertNotNull(result);
    }

    @Test
    void testExecuteWithFullShots() {
        String result = reloadCommand.execute(world, robot);
        assertNotNull(result);
    }
}
