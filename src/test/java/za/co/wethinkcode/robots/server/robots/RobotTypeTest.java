package za.co.wethinkcode.robots.server.robots;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RobotTypeTest {
    
    @Test
    void testRobotTypeValues() {
        assertEquals(3, RobotType.values().length);
        assertNotNull(RobotType.SNIPER);
        assertNotNull(RobotType.TANK);
        assertNotNull(RobotType.SCOUT);
    }
    
    @Test
    void testSniperProperties() {
        assertEquals("Sniper", RobotType.SNIPER.getDisplayName());
        assertEquals(5, RobotType.SNIPER.getShotDistance());
        assertEquals(1, RobotType.SNIPER.getMaxShots());
        assertEquals(3, RobotType.SNIPER.getMaxShield());
        assertEquals(8, RobotType.SNIPER.getVisibility());
    }
    
    @Test
    void testTankProperties() {
        assertEquals("Tank", RobotType.TANK.getDisplayName());
        assertEquals(2, RobotType.TANK.getShotDistance());
        assertEquals(5, RobotType.TANK.getMaxShots());
        assertEquals(8, RobotType.TANK.getMaxShield());
        assertEquals(5, RobotType.TANK.getVisibility());
    }
    
    @Test
    void testScoutProperties() {
        assertEquals("Scout", RobotType.SCOUT.getDisplayName());
        assertEquals(3, RobotType.SCOUT.getShotDistance());
        assertEquals(3, RobotType.SCOUT.getMaxShots());
        assertEquals(5, RobotType.SCOUT.getMaxShield());
        assertEquals(12, RobotType.SCOUT.getVisibility());
    }
    
    @Test
    void testFromString() {
        assertEquals(RobotType.SNIPER, RobotType.fromString("SNIPER"));
        assertEquals(RobotType.TANK, RobotType.fromString("TANK"));
        assertEquals(RobotType.SCOUT, RobotType.fromString("SCOUT"));
        
        // Case insensitive
        assertEquals(RobotType.SNIPER, RobotType.fromString("sniper"));
        assertEquals(RobotType.TANK, RobotType.fromString("tank"));
        assertEquals(RobotType.SCOUT, RobotType.fromString("scout"));
        
        // Display name
        assertEquals(RobotType.SNIPER, RobotType.fromString("Sniper"));
        assertEquals(RobotType.TANK, RobotType.fromString("Tank"));
        assertEquals(RobotType.SCOUT, RobotType.fromString("Scout"));
        
        // Invalid
        assertNull(RobotType.fromString("invalid"));
        assertNull(RobotType.fromString(null));
    }
    
    @Test
    void testToString() {
        String sniperString = RobotType.SNIPER.toString();
        assertTrue(sniperString.contains("Sniper"));
        assertTrue(sniperString.contains("Range:5"));
        assertTrue(sniperString.contains("Shots:1"));
        assertTrue(sniperString.contains("Shield:3"));
        assertTrue(sniperString.contains("Vision:8"));
    }
}
