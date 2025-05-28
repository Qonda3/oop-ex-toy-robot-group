package za.co.wethinkcode.robots.server.world;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ObstacleTypeTest {

    @Test
    void testObstacleTypeValues() {
        ObstacleType[] types = ObstacleType.values();
        assertTrue(types.length >= 2); // At least MOUNTAIN and LAKE should exist
        
        boolean hasMountain = false;
        boolean hasLake = false;
        
        for (ObstacleType type : types) {
            if (type.name().equals("MOUNTAIN")) hasMountain = true;
            if (type.name().equals("LAKE")) hasLake = true;
        }
        
        assertTrue(hasMountain);
        assertTrue(hasLake);
    }

    @Test
    void testObstacleTypeValueOf() {
        assertEquals(ObstacleType.MOUNTAIN, ObstacleType.valueOf("MOUNTAIN"));
        assertEquals(ObstacleType.LAKE, ObstacleType.valueOf("LAKE"));
    }

    @Test
    void testObstacleTypeInvalidValueOf() {
        assertThrows(IllegalArgumentException.class, () -> {
            ObstacleType.valueOf("INVALID");
        });
    }

    @Test
    void testObstacleTypeToString() {
        assertEquals("MOUNTAIN", ObstacleType.MOUNTAIN.toString());
        assertEquals("LAKE", ObstacleType.LAKE.toString());
    }

    @Test
    void testObstacleTypeName() {
        assertEquals("MOUNTAIN", ObstacleType.MOUNTAIN.name());
        assertEquals("LAKE", ObstacleType.LAKE.name());
    }

    @Test
    void testObstacleTypeOrdinal() {
        assertTrue(ObstacleType.MOUNTAIN.ordinal() >= 0);
        assertTrue(ObstacleType.LAKE.ordinal() >= 0);
        
        // Ensure all ordinals are different
        assertNotEquals(ObstacleType.MOUNTAIN.ordinal(), ObstacleType.LAKE.ordinal());
    }
}
