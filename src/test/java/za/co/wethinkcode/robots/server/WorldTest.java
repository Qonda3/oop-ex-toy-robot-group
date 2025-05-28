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

    @Test
    @DisplayName("Story: The Boundary - World edge validation")
    void testWorldBoundaries() {
        // Given: A 20x20 world (coordinates from -10 to +10)
        // When & Then: Valid positions should be accepted
        assertTrue(world.isValidPosition(0, 0));
        assertTrue(world.isValidPosition(10, 10));
        assertTrue(world.isValidPosition(-10, -10));

        // And invalid positions should be rejected
        assertFalse(world.isValidPosition(11, 0));
        assertFalse(world.isValidPosition(0, 11));
        assertFalse(world.isValidPosition(-11, 0));
        assertFalse(world.isValidPosition(0, -11));
    }

    @Test
    @DisplayName("Story: The Obstacle Course - Adding obstacles")
    void testAddObstacle() {
        // Given: An empty world
        assertEquals(0, world.getObstacles().size());

        // When: We add a mountain obstacle
        Obstacle mountain = new Obstacle(-5, 5, -3, 3, ObstacleType.MOUNTAIN);
        boolean added = world.addObstacle(mountain);

        // Then: Obstacle should be added successfully
        assertTrue(added);
        assertEquals(1, world.getObstacles().size());
    }

    @Test
    @DisplayName("Story: The Duel - Robot combat system")
    void testRobotCombat() {
        // Given: Two robots facing each other
        Robot sniper = new Robot("Shooter", RobotType.SNIPER, 0, 0);
        Robot target = new Robot("Target", RobotType.SCOUT, 0, 3); // 3 steps north

        world.addRobot(sniper);
        world.addRobot(target);

        // When: Sniper fires at target
        sniper.fire(); // Reduce ammo
        String result = world.fireShot(sniper);

        // Then: Target should be hit
        assertTrue(result.contains("Hit robot Target"));
        assertEquals(4, target.getShieldStrength()); // Scout starts with 5, now 4
    }

    @Test
    @DisplayName("Story: The Scout's Vision - Robot look command")
    void testRobotLook() {
        // Given: A scout robot with superior vision
        Robot scout = new Robot("Lookout", RobotType.SCOUT, 0, 0);
        world.addRobot(scout);

        // And another robot in the distance
        Robot distant = new Robot("Distant", RobotType.TANK, 0, 5);
        world.addRobot(distant);

        // When: Scout looks around
        List<String> visible = world.look(scout);

        // Then: Scout should see the distant robot
        assertFalse(visible.isEmpty());
        assertTrue(visible.stream().anyMatch(s -> s.contains("Robot Distant")));
    }

    @Test
    @DisplayName("Story: The Pit of Doom - Bottomless pit mechanics")
    void testBottomlessPit() {
        // Given: A world with a bottomless pit
        Obstacle pit = new Obstacle(5, 5, 7, 3, ObstacleType.BOTTOMLESS_PIT);
        world.addObstacle(pit);

        // When: We check if a position has a pit
        boolean hasPit = world.checkBottomlessPit(6, 4);

        // Then: The pit should be detected
        assertTrue(hasPit);
        assertFalse(world.checkBottomlessPit(0, 0)); // Safe position
    }
}





