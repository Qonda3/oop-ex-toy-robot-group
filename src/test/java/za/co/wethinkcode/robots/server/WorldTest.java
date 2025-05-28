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

