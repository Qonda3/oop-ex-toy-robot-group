package za.co.wethinkcode.robots.server;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class WorldTest {

    private World defaultWorld;
    private World customWorld;

    @BeforeEach
    public void setUp() {
        // Initialize the World objects before each test
        defaultWorld = new World(); // Should use the default width and height
        customWorld = new World(30, 40); // Custom world with width 30 and height 40
    }

    @Test
    public void testConstructor() {
        // Test that the default world is created with default width and height
        assertEquals(World.DEFAULT_WIDTH, defaultWorld.getWidth(), "Default world width should be 20");
        assertEquals(World.DEFAULT_HEIGHT, defaultWorld.getHeight(), "Default world height should be 20");
    }

    @Test
    public void testCustomConstructor() {
        // Test that the custom world constructor works as expected
        assertEquals(30, customWorld.getWidth(), "Custom world width should be 30");
        assertEquals(40, customWorld.getHeight(), "Custom world height should be 40");
    }

    @Test
    public void testGetWidth() {
        // Test that getWidth() returns the correct width
        assertEquals(20, defaultWorld.getWidth(), "getWidth() should return 20 for default world");
        assertEquals(30, customWorld.getWidth(), "getWidth() should return 30 for custom world");
    } 
   

    @Test
    public void testGetHeight() {
        // Test that getHeight() returns the correct height
        assertEquals(20, defaultWorld.getHeight(), "getHeight() should return 20 for default world");
        assertEquals(40, customWorld.getHeight(), "getHeight() should return 40 for custom world");
    }

    @Test
    public void testConstants() {
        // Test the constants for default world size
        assertEquals(20, World.DEFAULT_WIDTH, "DEFAULT_WIDTH should be 20");
        assertEquals(20, World.DEFAULT_HEIGHT, "DEFAULT_HEIGHT should be 20");
    }
}
