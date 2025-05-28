package za.co.wethinkcode.robots.server.commands;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.robots.RobotType;
import za.co.wethinkcode.robots.server.world.World;
import za.co.wethinkcode.robots.server.basic.Direction;

import static org.junit.jupiter.api.Assertions.*;

class TurnCommandTest {
    private World world;
    private Robot robot;

    @BeforeEach
    void setUp() {
        world = new World();
        robot = new Robot("TestBot", RobotType.SCOUT, 0, 0);
    }

    @Test
    void testTurnLeftCommand() {
        TurnCommand turnLeft = new TurnCommand("left");
        assertNotNull(turnLeft);
        assertTrue(turnLeft instanceof Command);
    }

    @Test
    void testExecuteTurnLeft() {
        robot.setDirection(Direction.NORTH);
        TurnCommand turnLeft = new TurnCommand("left");
        String result = turnLeft.execute(world, robot);
        
        assertNotNull(result);
        assertTrue(result.contains("\"result\":\"OK\""));
        assertEquals(Direction.WEST, robot.getCurrentDirection());
    }

    @Test
    void testExecuteWithDestroyedRobot() {
        // Destroy robot by calling takeDamage multiple times
        while (robot.takeDamage()) {
            // Keep taking damage until robot is destroyed
        }
        
        TurnCommand turnLeft = new TurnCommand("left");
        String result = turnLeft.execute(world, robot);
        
        assertNotNull(result);
        assertTrue(result.contains("Robot is destroyed"));
    }
}
