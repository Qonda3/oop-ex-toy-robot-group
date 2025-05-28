package za.co.wethinkcode.robots.server.config;

import org.junit.jupiter.api.Test;
import za.co.wethinkcode.robots.server.world.ObstacleType;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ConfigTest {
    
    @Test
    void testGetInstance() {
        Config config = Config.getInstance();
        assertNotNull(config);
        
        // Should return the same instance
        Config config2 = Config.getInstance();
        assertSame(config, config2);
    }
    
    @Test
    void testGetWorldWidth() {
        Config config = Config.getInstance();
        int width = config.getWorldWidth();
        assertTrue(width > 0);
    }
    
    @Test
    void testGetWorldHeight() {
        Config config = Config.getInstance();
        int height = config.getWorldHeight();
        assertTrue(height > 0);
    }
    
    @Test
    void testGetRobotVisibility() {
        Config config = Config.getInstance();
        int visibility = config.getRobotVisibility();
        assertTrue(visibility > 0);
    }
    
    @Test
    void testGetReloadTime() {
        Config config = Config.getInstance();
        int reloadTime = config.getReloadTime();
        assertTrue(reloadTime > 0);
    }
    
    @Test
    void testGetRepairTime() {
        Config config = Config.getInstance();
        int repairTime = config.getRepairTime();
        assertTrue(repairTime > 0);
    }
    
    @Test
    void testGetMaxShieldStrength() {
        Config config = Config.getInstance();
        int maxShield = config.getMaxShieldStrength();
        assertTrue(maxShield > 0);
    }
    
    @Test
    void testGetMaxShots() {
        Config config = Config.getInstance();
        int maxShots = config.getMaxShots();
        assertTrue(maxShots > 0);
    }
    
    @Test
    void testGetObstacles() {
        Config config = Config.getInstance();
        List<Config.ObstacleConfig> obstacles = config.getObstacles();
        assertNotNull(obstacles);
    }
    
    @Test
    void testObstacleConfigToString() {
        Config.ObstacleConfig obstacleConfig = new Config.ObstacleConfig(
                ObstacleType.MOUNTAIN, -10, 10, 10, -10);
        String str = obstacleConfig.toString();
        
        assertNotNull(str);
        assertTrue(str.contains("MOUNTAIN"));
        assertTrue(str.contains("-10"));
        assertTrue(str.contains("10"));
    }
    
    @Test
    void testToJsonString() {
        Config config = Config.getInstance();
        String json = config.toJsonString();
        
        assertNotNull(json);
        assertTrue(json.contains("world"));
        assertTrue(json.contains("robot"));
    }
    
    @Test
    void testIsValid() {
        Config config = Config.getInstance();
        boolean valid = config.isValid();
        
        // The default configuration should be valid
        assertTrue(valid);
    }
    
    @Test
    void testReload() {
        Config config = Config.getInstance();
        // Just testing that it doesn't throw exceptions
        assertDoesNotThrow(() -> config.reload());
    }
}
