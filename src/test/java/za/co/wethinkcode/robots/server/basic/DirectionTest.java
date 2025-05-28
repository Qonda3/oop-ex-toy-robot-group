package za.co.wethinkcode.robots.server.basic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DirectionTest {

    @Test
    void testDirectionValues() {
        // Test that all expected direction values exist
        assertEquals(4, Direction.values().length);
        assertNotNull(Direction.NORTH);
        assertNotNull(Direction.EAST);
        assertNotNull(Direction.SOUTH);
        assertNotNull(Direction.WEST);
    }

    @Test
    void testOppositeNorth() {
        assertEquals(Direction.SOUTH, Direction.NORTH.opposite());
    }

    @Test
    void testOppositeSouth() {
        assertEquals(Direction.NORTH, Direction.SOUTH.opposite());
    }

    @Test
    void testOppositeEast() {
        assertEquals(Direction.WEST, Direction.EAST.opposite());
    }

    @Test
    void testOppositeWest() {
        assertEquals(Direction.EAST, Direction.WEST.opposite());
    }

    @Test
    void testOppositeIsSymmetric() {
        // Test that opposite is symmetric: direction.opposite().opposite() == direction
        for (Direction direction : Direction.values()) {
            assertEquals(direction, direction.opposite().opposite());
        }
    }

    @Test
    void testDirectionToString() {
        assertEquals("NORTH", Direction.NORTH.toString());
        assertEquals("SOUTH", Direction.SOUTH.toString());
        assertEquals("EAST", Direction.EAST.toString());
        assertEquals("WEST", Direction.WEST.toString());
    }
}
