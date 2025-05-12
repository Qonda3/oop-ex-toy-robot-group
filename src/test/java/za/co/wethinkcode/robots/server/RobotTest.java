import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import za.co.wethinkcode.robots.server.*;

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
        assertTrue

