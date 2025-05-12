import org.junit.jupiter.api.Test;
import za.co.wethinkcode.robots.server.Position;
import static org.junit.jupiter.api.Assertions.*;

public class PositionTest {

    @Test
    public void testPositionCreation() {
        Position pos = new Position(5, 10);
        assertEquals(5, pos.getX());
        assertEquals(10, pos.getY());
    }

    @Test
    public void testIsInBounds() {
        Position pos = new Position(0, 0);
        Position topLeft = new Position(-10, 10);
        Position bottomRight = new Position(10, -10);
        assertTrue(pos.isIn(topLeft, bottomRight));
    }
}
