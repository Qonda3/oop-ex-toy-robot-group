import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import za.co.wethinkcode.robots.server.*;

import static org.junit.jupiter.api.Assertions.*;

public class RobotsCommandTest {

    private World world;
    private Robot robot;
    private RobotsCommand robotsCommand;

    @BeforeEach
    public void setUp() {
        world = new World(10, 10);
        robot = new Robot("TestBot");
        world.addRobot(robot);
        robotsCommand = new RobotsCommand();
    }

    @Test
    public void testExecuteWithOneRobot() {
        String result = robotsCommand.execute(world, robot);

        assertTrue(result.contains("Robots

