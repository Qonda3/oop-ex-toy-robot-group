import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import za.co.wethinkcode.robots.server.*;

import static org.junit.jupiter.api.Assertions.*;

public class StateCommandTest {

    private World world;
    private Robot robot;
    private StateCommand stateCommand;

    @BeforeEach
    public void setup() {
        world = new World();
        robot = new Robot("TestBot");
        stateCommand = new StateCommand();
    }

    @Test
    public void testStateCommandOutputWithDefaults() {
        String result = stateCommand.execute(world, robot);

        // Validate basic parts of the response
        assertTrue(result.contains("Position: (0,0)"));
        assertTrue(result.contains("Direction: NORTH"));
        assertTrue(result.contains("Shield: 5"));
        assertTrue(result.contains("Shots: 10"));
        assertTrue(result.contains("Status: NORMAL"));
    }

    @Test
    public void testStateCommandAfterPositionChange() {
        robot.updatePosition(10);  // Moves NORTH by default
        String result = stateCommand.execute(world, robot);
        assertTrue(result.contains("Position: (0,10)"));
    }

    @Test
    public void testStateCommandAfterDirectionChange() {
        robot.setDirection(Direction.EAST);
        String result = stateCommand.execute(world, robot);
        assertTrue(result.contains("Direction: EAST"));
    }
}


