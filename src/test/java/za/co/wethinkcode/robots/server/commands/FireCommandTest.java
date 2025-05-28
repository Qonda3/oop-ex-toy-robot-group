package za.co.wethinkcode.robots.server.commands;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.robots.RobotType;
import za.co.wethinkcode.robots.server.world.World;

import static org.junit.jupiter.api.Assertions.*;

class FireCommandTest {
    private FireCommand fireCommand;
    private World world;
    private Robot robot;

    @BeforeEach
    void setUp() {
        fireCommand = new FireCommand();
        world = new World();
        robot = new Robot("TestBot", RobotType.SCOUT, 0, 0);
        world.addRobot(robot);
    }

    @Test
    void testFireCommandCreation() {
        assertNotNull(fireCommand);
        assertTrue(fireCommand instanceof Command);
    }

    @Test
    void testExecuteWithValidRobot() {
        String result = fireCommand.execute(world, robot);
        assertNotNull(result);
    }

    @Test
    void testExecuteWithNoShots() {
        // Deplete all shots
        while (robot.getShots() > 0) {
            robot.fire();
        }
        String result = fireCommand.execute(world, robot);
        assertNotNull(result);
    }
}
