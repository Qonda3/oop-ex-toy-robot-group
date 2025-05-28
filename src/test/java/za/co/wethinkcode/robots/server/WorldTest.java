package za.co.wethinkcode.robots.server;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class WorldTest {

    @Test
    public void testDefaultConstructor() {
        // When I create a world with the default constructor
        World world = new World();

        // Then the world should have the default dimensions
        assertEquals(World.DEFAULT_WIDTH, world.getWidth());
        assertEquals(World.DEFAULT_HEIGHT, world.getHeight());

        // And should have one default obstacle
        assertEquals(1, world.getObstacles().size());
    }

    @Test
    public void testCustomConstructor() {
        // When I create a world with custom dimensions
        int width = 30;
        int height = 30;
        World world = new World(width, height);

        // Then the world should have those dimensions
        assertEquals(width, world.getWidth());
        assertEquals(height, world.getHeight());
    }

    @Test
    public void testAddObstacle() {
        // Given a world
        World world = new World();
        int initialObstacleCount = world.getObstacles().size();

        // When I add a new obstacle
        Obstacle newObstacle = new Obstacle(5, 5, 1);
        world.addObstacle(newObstacle);

        // Then the obstacle should be in the world's obstacle list
        assertEquals(initialObstacleCount + 1, world.getObstacles().size());
        assertTrue(world.getObstacles().contains(newObstacle));
    }

    @Test
    public void testAddRobot() {
        // Given a world
        World world = new World();

        // When I add a robot with a valid position
        Robot robot = new Robot("TestBot", new Position(0, 0), Direction.NORTH);
        boolean result = world.addRobot(robot);

        // Then the robot should be added successfully
        assertTrue(result);
        assertEquals(robot, world.getRobot("TestBot"));
        assertTrue(world.getRobotNames().contains("TestBot"));
    }

    @Test
    public void testAddRobotWithDuplicateName() {
        // Given a world with a robot
        World world = new World();
        Robot robot1 = new Robot("TestBot", new Position(0, 0), Direction.NORTH);
        world.addRobot(robot1);

        // When I try to add another robot with the same name but different position
        Robot robot2 = new Robot("TestBot", new Position(5, 5), Direction.SOUTH);
        boolean result = world.addRobot(robot2);

        // Then the robot should not be added
        assertFalse(result);
        assertEquals(1, world.getRobotNames().size());
    }

    @Test
    public void testAddRobotWithInvalidPosition() {
        // Given a world
        World world = new World();

        // When I try to add a robot outside the world boundaries
        Robot robot = new Robot("OutOfBoundsBot", new Position(100, 100), Direction.NORTH);
        boolean result = world.addRobot(robot);

        // Then the robot should not be added
        assertFalse(result);
        assertNull(world.getRobot("OutOfBoundsBot"));
    }

    @Test
    public void testAddRobotCollidingWithObstacle() {
        // Given a world with an obstacle at (0,5)
        World world = new World();

        // When I try to add a robot at the obstacle position
        Robot robot = new Robot("CollisionBot", new Position(0, 5), Direction.NORTH);
        boolean result = world.addRobot(robot);

        // Then the robot should not be added
        assertFalse(result);
        assertNull(world.getRobot("CollisionBot"));
    }

    @Test
    public void testIsValidPosition() {
        // Given a world
        World world = new World();

        // Then positions within bounds and not colliding with obstacles should be valid
        assertTrue(world.isValidPosition(0, 0));
        assertTrue(world.isValidPosition(5, 5));

        // And positions outside bounds should be invalid
        assertFalse(world.isValidPosition(100, 100));
        assertFalse(world.isValidPosition(-100, -100));

        // And positions colliding with obstacles should be invalid
        assertFalse(world.isValidPosition(0, 5)); // Default obstacle position
    }

    @Test
    public void testLookWithNoObstacles() {
        // Given a world with no additional obstacles and one robot
        World world = new World(20, 20);
        // Remove the default obstacle
        world.getObstacles().clear();

        Robot robot = new Robot("LookBot", new Position(0, 0), Direction.NORTH);
        world.addRobot(robot);

        // When the robot looks around
        List<String> visibleObjects = world.look(robot);

        // Then it should see the edges of the world in all directions
        assertEquals(4, visibleObjects.size());
        assertTrue(visibleObjects.contains("Edge of the world 10 steps NORTH"));
        assertTrue(visibleObjects.contains("Edge of the world 10 steps SOUTH"));
        assertTrue(visibleObjects.contains("Edge of the world 10 steps EAST"));
        assertTrue(visibleObjects.contains("Edge of the world 10 steps WEST"));
    }

    @Test
    public void testLookWithObstacle() {
        // Given a world with a robot and an obstacle to the north
        World world = new World();
        // Clear default obstacles
        world.getObstacles().clear();
        // Add an obstacle 3 steps north of the robot
        world.addObstacle(new Obstacle(0, 3, 1));

        Robot robot = new Robot("LookBot", new Position(0, 0), Direction.NORTH);
        world.addRobot(robot);

        // When the robot looks around
        List<String> visibleObjects = world.look(robot);

        // Then it should see the obstacle to the north and edges in other directions
        assertTrue(visibleObjects.contains("Obstacle at position (0,3) 3 steps NORTH"));
        assertTrue(visibleObjects.contains("Edge of the world 10 steps SOUTH"));
        assertTrue(visibleObjects.contains("Edge of the world 10 steps EAST"));
        assertTrue(visibleObjects.contains("Edge of the world 10 steps WEST"));
    }

    @Test
    public void testLookWithOtherRobot() {
        // Given a world with two robots
        World world = new World();
        // Clear default obstacles
        world.getObstacles().clear();

        Robot robot1 = new Robot("LookBot", new Position(0, 0), Direction.NORTH);
        Robot robot2 = new Robot("TargetBot", new Position(0, 5), Direction.SOUTH);

        world.addRobot(robot1);
        world.addRobot(robot2);

        // When robot1 looks around
        List<String> visibleObjects = world.look(robot1);

        // Then it should see robot2 to the north and edges in other directions
        assertTrue(visibleObjects.contains("Robot TargetBot at position (0,5) 5 steps NORTH"));
        assertTrue(visibleObjects.contains("Edge of the world 10 steps SOUTH"));
        assertTrue(visibleObjects.contains("Edge of the world 10 steps EAST"));
        assertTrue(visibleObjects.contains("Edge of the world 10 steps WEST"));
    }

    @Test
    public void testDump() {
        // Given a world with a robot and an obstacle
        World world = new World(10, 10);
        // Clear default obstacles
        world.getObstacles().clear();

        world.addObstacle(new Obstacle(3, 3, 1));
        world.addRobot(new Robot("DumpBot", new Position(0, 0), Direction.NORTH));

        // When I call the dump method
        String dump = world.dump();

        // Then it should contain information about the world, obstacles, and robots
        assertTrue(dump.contains("World: 10x10"));
        assertTrue(dump.contains("Obstacles: 1"));
        assertTrue(dump.contains("Robots: 1"));
        assertTrue(dump.contains("DumpBot"));
    }
}