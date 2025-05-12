package za.co.wethinkcode.robots.server;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RobotTest {

    private Robot robot;

    @BeforeEach
    public void setUp() {
        robot = new Robot("TestBot");
    }

    @Test
    public void testName() {
        assertEquals("TestBot", robot.getName());
    }

    @Test
    public void testInitialStatusIsReady() {
        robot.getStatus(); // prints to console
        assertTrue(robot.isActive());
    }

    @Test
    public void testSetStatus() {
        robot.setStatus("Inactive");
        assertFalse(robot.isActive());
    }

    @Test
    public void testInitialPositionIsZeroZero() {
        Position pos = robot.getPosition();
        assertEquals(0, pos.getX());
        assertEquals(0, pos.getY());
    }

    @Test
    public void testUpdatePositionNorth() {
        robot.setDirection(Direction.NORTH);
        boolean moved = robot.updatePosition(10);
        assertTrue(moved);
        assertEquals(0, robot.getPosition().getX());
        assertEquals(10, robot.getPosition().getY());
    }

    @Test
    public void testRobotInitialization() {
        Robot robot = new Robot("TestBot");

        assertEquals("TestBot", robot.getName());
        assertEquals("Ready", robot.getStatus());
        assertEquals(0, robot.getPosition().getX());
        assertEquals(0, robot.getPosition().getY());
        assertEquals(Direction.NORTH, robot.getCurrentDirection());
        assertTrue(robot.getHistory().isEmpty());
    }

    @Test
    public void testUpdatePositionWithinBounds() {
        Robot robot = new Robot("TestBot");

        boolean moved = robot.updatePosition(10);
        assertTrue(moved);
        assertEquals(0, robot.getPosition().getX());
        assertEquals(10, robot.getPosition().getY());
    }

    @Test
    public void testUpdatePositionOutOfBounds() {
        Robot robot = new Robot("TestBot");

        boolean moved = robot.updatePosition(300); // Exceeds the boundary
        assertFalse(moved);
        assertEquals(0, robot.getPosition().getX());
        assertEquals(0, robot.getPosition().getY());
    }

    @Test
    public void testChangeDirection() {
        Robot robot = new Robot("TestBot");

        robot.setDirection(Direction.EAST);
        assertEquals(Direction.EAST, robot.getCurrentDirection());

        robot.setDirection(Direction.SOUTH);
        assertEquals(Direction.SOUTH, robot.getCurrentDirection());
    }

    @Test
    public void testUpdateStatus() {
        Robot robot = new Robot("TestBot");

        robot.setStatus("Active");
        assertEquals("Active", robot.getStatus());

        robot.setStatus("Shutdown");
        assertEquals("Shutdown", robot.getStatus());
    }

    @Test
    public void testAddToHistory() {
        Robot robot = new Robot("TestBot");

        robot.updateHistory("forward 10");
        robot.updateHistory("left");
        robot.updateHistory("invalidCommand");

        ArrayList<String> history = robot.getHistory();
        assertEquals(2, history.size());
        assertTrue(history.contains("forward 10"));
        assertTrue(history.contains("left"));
        assertFalse(history.contains("invalidCommand"));
    }

    @Test
    public void testIsActive() {
        Robot robot = new Robot("TestBot");

        assertTrue(robot.isActive()); // Default status is "Ready"

        robot.setStatus("Active");
        assertTrue(robot.isActive());

        robot.setStatus("Shutdown");
        assertFalse(robot.isActive());
    }

    @Test
    public void testToString() {
        Robot robot = new Robot("TestBot");

        String expected = "Robot{name='TestBot', position=(0,0), direction=NORTH}";
        assertEquals(expected, robot.toString());
    }
}


