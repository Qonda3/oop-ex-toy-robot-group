package za.co.wethinkcode.robots.server.commands;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.robots.RobotType;
import za.co.wethinkcode.robots.server.world.World;

import static org.junit.jupiter.api.Assertions.*;

class RepairCommandTest {
    private RepairCommand repairCommand;
    private World world;
    private Robot robot;

    @BeforeEach
    void setUp() {
        repairCommand = new RepairCommand();
        world = new World();
        robot = new Robot("TestBot", RobotType.SCOUT, 0, 0);
        world.addRobot(robot);
    }

    @Test
    void testRepairCommandCreation() {
        assertNotNull(repairCommand);
        assertTrue(repairCommand instanceof Command);
    }

    @Test
    void testExecuteWithDamagedRobot() {
        robot.takeDamage(); // Damage the robot
        String result = repairCommand.execute(world, robot);
        assertNotNull(result);
    }

    @Test
    void testExecuteWithFullShield() {
        String result = repairCommand.execute(world, robot);
        assertNotNull(result);
    }
}
