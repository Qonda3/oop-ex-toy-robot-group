package za.co.wethinkcode.robots.server;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

/**
 * TDD Story Chapter 3: "The Arena"
 *
 * With robots defined, we needed a world for them to inhabit.
 * These tests drove the creation of the World class and its mechanics.
 */
class WorldTest {

    private World world;

    @BeforeEach
    void setUp() {
        world = new World(20, 20);
    }

    @Test
    @DisplayName("Story: Building the Arena - World creation")
    void testWorldCreation() {
        // Given: We need a world for robot battles
        // When: We create a world
        World testWorld = new World(10, 10);

        // Then: It should have the specified dimensions
        assertEquals(10, testWorld.getWidth());
        assertEquals(10, testWorld.getHeight());
        assertTrue(testWorld.getRobotNames().isEmpty());
    }

    @Test
    @DisplayName("Story: The First Inhabitant - Adding robots to world")
    void testAddRobotToWorld() {
        // Given: An empty world and a scout robot
        Robot scout = new Robot("Pioneer", RobotType.SCOUT, 0, 0);

        // When: We add the robot to the world
        boolean added = world.addRobot(scout);

        // Then: Robot should be successfully added
        assertTrue(added);
        assertEquals(1, world.getRobotNames().size());
        assertEquals("Pioneer", world.getRobotNames().get(0));
        assertEquals(scout, world.getRobot("Pioneer"));
    }

    @Test
    @DisplayName("Story: No Duplicates - Preventing duplicate robot names")
    void testPreventDuplicateRobotNames() {
        // Given: A world with one robot
        Robot first = new Robot("Duplicate", RobotType.SCOUT, 0, 0);
        world.addRobot(first);

        // When: We try to add another robot with the same name
        Robot second = new Robot("Duplicate", RobotType.TANK, 1, 1);
        boolean added = world.addRobot(second);

        // Then: Second robot should be rejected
        assertFalse(added);
        assertEquals(1, world.getRobotNames().size());
    }



