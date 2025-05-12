import org.junit.jupiter.api.Test;
import za.co.wethinkcode.robots.server.*;

import static org.junit.jupiter.api.Assertions.*;

public class QuitCommandTest {

    @Test
    public void testExecuteReturnsGoodbyeMessage() {
        // Arrange
        World world = new World();
        Robot robot = new Robot("TestBot");
        QuitCommand quitCommand = new QuitCommand();

        // Act
        String result = quitCommand.execute(world, robot);

        // Assert
        assertEquals("Goodbye!", result);
    }
}
