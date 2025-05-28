package za.co.wethinkcode.robots;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.TestInstance;

/**
 * Base test configuration class that can be extended by other test classes
 * to provide common setup and utilities.
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class TestConfiguration {

    @BeforeAll
    void setupTestEnvironment() {
        // Set system properties for testing
        System.setProperty("test.mode", "true");
        System.setProperty("config.file", "test-world.json");

        // Initialize any test-specific configurations
        initializeTestConfig();
    }

    protected void initializeTestConfig() {
        // Override in subclasses if needed
    }

    /**
     * Utility method to create a test world with standard dimensions
     */
    protected za.co.wethinkcode.robots.server.World createTestWorld() {
        return new za.co.wethinkcode.robots.server.World(10, 10);
    }

    /**
     * Utility method to create a test robot of specified type
     */
    protected za.co.wethinkcode.robots.server.Robot createTestRobot(
            String name,
            za.co.wethinkcode.robots.server.RobotType type) {
        return new za.co.wethinkcode.robots.server.Robot(name, type, 0, 0);
    }
}

