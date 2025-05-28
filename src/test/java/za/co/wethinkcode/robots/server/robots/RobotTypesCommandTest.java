package za.co.wethinkcode.robots.server.robots;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import za.co.wethinkcode.robots.server.commands.Command;
import za.co.wethinkcode.robots.server.world.World;

import static org.junit.jupiter.api.Assertions.*;

class RobotTypesCommandTest {
    private RobotTypesCommand robotTypesCommand;
    private World world;
    private Robot robot;

    @BeforeEach
    void setUp() {
        robotTypesCommand = new RobotTypesCommand();
        world = new World();
        robot = new Robot("TestBot", RobotType.SCOUT, 0, 0);
    }

    @Test
    void testRobotTypesCommandCreation() {
        assertNotNull(robotTypesCommand);
        assertTrue(robotTypesCommand instanceof Command);
    }

    @Test
    void testExecute() {
        String result = robotTypesCommand.execute(world, robot);
        assertNotNull(result);
        
        // Should contain information about all robot types
        assertTrue(result.contains("SNIPER") || result.contains("Sniper"));
        assertTrue(result.contains("TANK") || result.contains("Tank"));
        assertTrue(result.contains("SCOUT") || result.contains("Scout"));
    }

    @Test
    void testExecuteWithNullRobot() {
        String result = robotTypesCommand.execute(world, null);
        assertNotNull(result);
        // Should still return robot types information even with null robot
    }

    @Test
    void testExecuteWithNullWorld() {
        String result = robotTypesCommand.execute(null, robot);
        assertNotNull(result);
        // Should still return robot types information even with null world
    }

    @Test
    void testExecuteReturnsValidJson() {
        String result = robotTypesCommand.execute(world, robot);
        assertNotNull(result);
        
        // Basic JSON structure check
        assertTrue(result.contains("{") && result.contains("}"));
    }

    @Test
    void testExecuteContainsAllRobotTypes() {
        String result = robotTypesCommand.execute(world, robot);
        
        // Check that all robot types are mentioned
        for (RobotType type : RobotType.values()) {
            assertTrue(result.contains(type.name()) || result.contains(type.getDisplayName()));
        }
    }
}
