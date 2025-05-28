package za.co.wethinkcode.robots.server;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import za.co.wethinkcode.robots.protocol.Request;
import java.util.Arrays;

/**
 * TDD Story Chapter 4: "The Command Center"
 *
 * With robots and world in place, we needed a command system.
 * These tests drove the implementation of various command classes.
 */
class CommandTest {

    private World world;
    private Robot robot;

    @BeforeEach
    void setUp() {
        world = new World(20, 20);
        robot = new Robot("TestBot", RobotType.SCOUT, 0, 0);
        world.addRobot(robot);
    }

    @Test
    @DisplayName("Story: The Launch Sequence - Creating robots via command")
    void testLaunchCommand() {
        // Given: A launch command for a sniper
        LaunchCommand command = new LaunchCommand("Sniper1", "SNIPER");

        // When: We execute the launch command
        String result = command.execute(world, null);

        // Then: A sniper should be created successfully
        assertTrue(result.contains("\"result\":\"OK\""));
        assertTrue(result.contains("Ready"));
        assertNotNull(world.getRobot("Sniper1"));
        assertEquals(RobotType.SNIPER, world.getRobot("Sniper1").getRobotType());
    }

    @Test
    @DisplayName("Story: Invalid Launch - Wrong robot type")
    void testInvalidRobotTypeLaunch() {
        // Given: A launch command with invalid robot type
        LaunchCommand command = new LaunchCommand("Invalid", "WIZARD");

        // When: We execute the launch command
        String result = command.execute(world, null);

        // Then: Command should fail with error
        assertTrue(result.contains("\"result\":\"ERROR\""));
        assertTrue(result.contains("Invalid robot type"));
    }

    @Test
    @DisplayName("Story: The March - Forward movement command")
    void testForwardCommand() {
        // Given: A forward command for 3 steps
        ForwardCommand command = new ForwardCommand(3);

        // When: We execute the command
        String result = command.execute(world, robot);

        // Then: Robot should move forward
        assertTrue(result.contains("\"result\":\"OK\""));
        assertTrue(result.contains("Done"));
        assertEquals(3, robot.getPosition().getY()); // Moved north
    }

    @Test
    @DisplayName("Story: The Retreat - Backward movement command")
    void testBackCommand() {
        // Given: A back command for 2 steps
        BackCommand command = new BackCommand(2);

        // When: We execute the command
        String result = command.execute(world, robot);

        // Then: Robot should move backward
        assertTrue(result.contains("\"result\":\"OK\""));
        assertTrue(result.contains("Done"));
        assertEquals(-2, robot.getPosition().getY()); // Moved south
    }


    @Test
    @DisplayName("Story: The Turn - Changing direction")
    void testTurnCommand() {
        // Given: A turn right command
        TurnCommand command = new TurnCommand("right");
        assertEquals(Direction.NORTH, robot.getCurrentDirection());

        // When: We execute the turn command
        String result = command.execute(world, robot);

        // Then: Robot should face east
        assertTrue(result.contains("\"result\":\"OK\""));
        assertEquals(Direction.EAST, robot.getCurrentDirection());
    }

    @Test
    @DisplayName("Story: The Arsenal - Fire command")
    void testFireCommand() {
        // Given: A fire command and a robot with ammo
        FireCommand command = new FireCommand();
        int initialShots = robot.getShots();

        // When: We execute the fire command
        String result = command.execute(world, robot);

        // Then: Robot should fire successfully
        assertTrue(result.contains("\"result\":\"OK\""));
        assertEquals(initialShots - 1, robot.getShots());
    }

    @Test
    @DisplayName("Story: The Mechanic - Repair command")
    void testRepairCommand() {
        // Given: A damaged robot and repair command
        robot.takeDamage(); // Damage the robot
        RepairCommand command = new RepairCommand();

        // When: We execute the repair command
        String result = command.execute(world, robot);

        // Then: Robot should start repairing
        assertTrue(result.contains("\"result\":\"OK\""));
        assertTrue(result.contains("Repairing"));
        assertTrue(robot.isRepairing());
    }

    @Test
    @DisplayName("Story: The Reload - Ammunition replenishment")
    void testReloadCommand() {
        // Given: A robot with reduced ammo and reload command
        robot.fire(); // Use some ammo
        ReloadCommand command = new ReloadCommand();

        // When: We execute the reload command
        String result = command.execute(world, robot);

        // Then: Robot should start reloading
        assertTrue(result.contains("\"result\":\"OK\""));
        assertTrue(result.contains("Reloading"));
        assertTrue(robot.isReloading());
    }

    @Test
    @DisplayName("Story: The Parser - Command parsing from JSON")
    void testCommandParsing() {
        // Given: Various JSON requests
        Request launchRequest = new Request("TestBot", "launch", Arrays.asList("TANK"));
        Request forwardRequest = new Request("TestBot", "forward", Arrays.asList(5));
        Request turnRequest = new Request("TestBot", "turn", Arrays.asList("left"));

        // When: We parse the commands
        Command launchCmd = CommandParser.parse(launchRequest);
        Command forwardCmd = CommandParser.parse(forwardRequest);
        Command turnCmd = CommandParser.parse(turnRequest);

        // Then: Correct command types should be returned
        assertTrue(launchCmd instanceof LaunchCommand, "Should be LaunchCommand");
        assertTrue(forwardCmd instanceof ForwardCommand, "Should be ForwardCommand");
        assertTrue(turnCmd instanceof TurnCommand, "Should be TurnCommand");
    }
}







