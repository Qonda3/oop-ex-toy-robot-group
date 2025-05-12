
import org.junit.jupiter.api.Test;
import za.co.wethinkcode.robots.server.Obstacle;
import static org.junit.jupiter.api.Assertions.*;

public class ObstacleTest {

    @Test
    public void testObstacleCreation() {
        Obstacle obs = new Obstacle(3, 4, 2);
        assertEquals(3, obs.getX());
        assertEquals(4, obs.getY());
        assertEquals(2, obs.getSize());
    }
}
