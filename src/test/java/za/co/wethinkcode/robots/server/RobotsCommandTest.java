package za.co.wethinkcode.robots.server;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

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

        assertTrue(result.contains("Robots"));
    }

    @Test
    public void testExecuteWithNoRobots() {
        // Mock the World class
        World mockWorld = mock(World.class);
        when(mockWorld.getRobotNames()).thenReturn(Collections.emptyList());

        // Create the RobotsCommand instance
        RobotsCommand command = new RobotsCommand();

        // Execute the command
        String result = command.execute(mockWorld, null);

        // Verify the result
        assertEquals("Robots in the world:\n  None", result);
        verify(mockWorld, times(1)).getRobotNames();
    }

    @Test
    public void testExecuteWithMultipleRobots() {
        // Mock the World class
        World mockWorld = mock(World.class);
        when(mockWorld.getRobotNames()).thenReturn(Arrays.asList("Robot1", "Robot2"));

        // Mock Robot1
        Robot mockRobot1 = mock(Robot.class);
        Position mockPosition1 = mock(Position.class);
        when(mockPosition1.getX()).thenReturn(0);
        when(mockPosition1.getY()).thenReturn(0);
        when(mockRobot1.getPosition()).thenReturn(mockPosition1);
        when(mockRobot1.getCurrentDirection()).thenReturn(Direction.NORTH);
        when(mockRobot1.isActive()).thenReturn(true);
        when(mockWorld.getRobot("Robot1")).thenReturn(mockRobot1);

        // Mock Robot2
        Robot mockRobot2 = mock(Robot.class);
        Position mockPosition2 = mock(Position.class);
        when(mockPosition2.getX()).thenReturn(1);
        when(mockPosition2.getY()).thenReturn(1);
        when(mockRobot2.getPosition()).thenReturn(mockPosition2);
        when(mockRobot2.getCurrentDirection()).thenReturn(Direction.EAST);
        when(mockRobot2.isActive()).thenReturn(false);
        when(mockWorld.getRobot("Robot2")).thenReturn(mockRobot2);

        // Create the RobotsCommand instance
        RobotsCommand command = new RobotsCommand();

        // Execute the command
        String result = command.execute(mockWorld, null);

        // Verify the result
        String expected = "Robots in the world:\n" +
                "  Robot1 - Position: (0,0), Direction: NORTH, Status: Active\n" +
                "  Robot2 - Position: (1,1), Direction: EAST, Status: Shutdown\n";
        assertEquals(expected, result);
        verify(mockWorld, times(1)).getRobotNames();
        verify(mockWorld, times(1)).getRobot("Robot1");
        verify(mockWorld, times(1)).getRobot("Robot2");
    }

    @Test
    public void testExecuteWithMissingRobot() {
        // Mock the World class
        World mockWorld = mock(World.class);
        when(mockWorld.getRobotNames()).thenReturn(Collections.singletonList("Robot1"));
        when(mockWorld.getRobot("Robot1")).thenReturn(null);

        // Create the RobotsCommand instance
        RobotsCommand command = new RobotsCommand();

        // Execute the command
        String result = command.execute(mockWorld, null);

        // Verify the result
        String expected = "Robots in the world:\n" +
                "  Robot1 - Robot not found\n";
        assertEquals(expected, result);
        verify(mockWorld, times(1)).getRobotNames();
        verify(mockWorld, times(1)).getRobot("Robot1");
    }
}

