package za.co.wethinkcode.robots.server;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

/**
 * TDD Story Chapter 5: "The Configuration Scrolls"
 *
 * To make our world configurable, we needed a configuration system.
 * These tests drove the implementation of the Config class.
 */
class ConfigTest {

    @Test
    @DisplayName("Story: The Singleton - Configuration instance")
    void testConfigSingleton() {
        // Given: We need a single configuration instance
        // When: We get the config instance multiple times
        Config config1 = Config.getInstance();
        Config config2 = Config.getInstance();

        // Then: Both should be the same instance
        assertSame(config1, config2);
        assertNotNull(config1);
    }

    @Test
    @DisplayName("Story: The World Dimensions - Reading world size")
    void testWorldConfiguration() {
        // Given: A configuration instance
        Config config = Config.getInstance();

        // When: We read world dimensions
        int width = config.getWorldWidth();
        int height = config.getWorldHeight();

        // Then: Dimensions should be positive
        assertTrue(width > 0);
        assertTrue(height > 0);
    }

    @Test
    @DisplayName("Story: The Robot Specs - Reading robot configuration")
    void testRobotConfiguration() {
        // Given: A configuration instance
        Config config = Config.getInstance();

        // When: We read robot specifications
        int visibility = config.getRobotVisibility();
        int reloadTime = config.getReloadTime();
        int repairTime = config.getRepairTime();
        int maxShield = config.getMaxShieldStrength();
        int maxShots = config.getMaxShots();

        // Then: All values should be positive
        assertTrue(visibility > 0);
        assertTrue(reloadTime > 0);
        assertTrue(repairTime > 0);
        assertTrue(maxShield > 0);
        assertTrue(maxShots > 0);
    }

