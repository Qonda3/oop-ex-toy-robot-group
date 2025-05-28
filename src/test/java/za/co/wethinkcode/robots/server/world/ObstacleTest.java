package za.co.wethinkcode.robots.server.world;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ObstacleTest {
    
    @Test
    void testObstacleCreation() {
        Obstacle obstacle = new Obstacle(-10, -10, 10, 10, ObstacleType.MOUNTAIN);
        assertNotNull(obstacle);
        assertEquals(ObstacleType.MOUNTAIN, obstacle.getType());
    }
    
    @Test
    void testContains() {
        Obstacle obstacle = new Obstacle(-10, -10, 10, 10, ObstacleType.MOUNTAIN);
        assertTrue(obstacle.contains(0, 0));
        assertTrue(obstacle.contains(-10, -10));
        assertTrue(obstacle.contains(10, 10));
        assertFalse(obstacle.contains(11, 11));
        assertFalse(obstacle.contains(-11, -11));
    }
    
    @Test
    void testOverlaps() {
        Obstacle obstacle1 = new Obstacle(-10, -10, 10, 10, ObstacleType.MOUNTAIN);
        Obstacle obstacle2 = new Obstacle(5, 5, 15, 15, ObstacleType.MOUNTAIN);
        Obstacle obstacle3 = new Obstacle(20, 20, 30, 30, ObstacleType.MOUNTAIN);
        
        assertTrue(obstacle1.overlaps(obstacle2));
        assertTrue(obstacle2.overlaps(obstacle1));
        assertFalse(obstacle1.overlaps(obstacle3));
        assertFalse(obstacle3.overlaps(obstacle1));
    }
    
    @Test
    void testBlocksMovement() {
        Obstacle mountain = new Obstacle(-10, -10, 10, 10, ObstacleType.MOUNTAIN);
        Obstacle lake = new Obstacle(-10, -10, 10, 10, ObstacleType.LAKE);
        
        assertTrue(mountain.blocksMovement());
        assertTrue(lake.blocksMovement());
    }
    
    @Test
    void testBlocksVision() {
        Obstacle mountain = new Obstacle(-10, -10, 10, 10, ObstacleType.MOUNTAIN);
        Obstacle lake = new Obstacle(-10, -10, 10, 10, ObstacleType.LAKE);
        
        assertTrue(mountain.blocksVision());
        assertFalse(lake.blocksVision());
    }
    
    @Test
    void testToString() {
        Obstacle obstacle = new Obstacle(-10, -10, 10, 10, ObstacleType.MOUNTAIN);
        String str = obstacle.toString();
        
        assertNotNull(str);
        assertTrue(str.contains("MOUNTAIN"));
        assertTrue(str.contains("-10"));
        assertTrue(str.contains("10"));
    }
}
