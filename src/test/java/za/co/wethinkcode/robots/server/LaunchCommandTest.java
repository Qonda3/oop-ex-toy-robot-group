package za.co.wethinkcode.robots.server;

import org.junit.jupiter.api.*;
import org.mockito.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class LaunchCommandTest {

    @Mock private World mockWorld;
    @Mock private Robot mockRobot;

    private LaunchCommand launchCommand;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this); // Initializes the mock objects
        launchCommand = new LaunchCommand("Robot1");
    }

    @Test
    void testExecute_launchNewRobot() {
        // Simulate world adding the robot successfully
        when(mockWorld.addRobot(any(Robot.class))).thenReturn(true);

        // Call execute() with a null robot (new robot being launched)
        String result = launchCommand.execute(mockWorld, null);

        // Verify the expected result
        assertEquals("Robot Robot1 launched successfully at position (0,0)", result);
        verify(mockWorld, times(1)).addRobot(any(Robot.class)); // Verify addRobot() was called
    }

    @Test
    void testExecute_robotAlreadyExists() {
        // Simulate that the robot already exists
        when(mockWorld.addRobot(any(Robot.class))).thenReturn(false);

        // Create an existing robot (not null)
        String result = launchCommand.execute(mockWorld, mockRobot);

        // Verify that the robot already exists message is returned
        assertEquals("Robot Robot1 already exists.", result);
    }

    @Test
    void testExecute_failedToLaunchRobot() {
        // Simulate that adding the robot fails (name already exists or position is invalid)
        when(mockWorld.addRobot(any(Robot.class))).thenReturn(false);

        // Call execute() with a null robot (new robot being launched)
        String result = launchCommand.execute(mockWorld, null);

        // Verify the expected result when robot cannot be launched
        assertEquals("Could not launch robot Robot1. Name already exists or position is invalid.", result);
    }

    @Test
    void testExecute_successfulLaunch() {
        // Simulate that the world can successfully add the robot
        when(mockWorld.addRobot(any(Robot.class))).thenReturn(true);

        // Call execute() with a null robot (new robot being launched)
        String result = launchCommand.execute(mockWorld, null);

        // Verify the robot is successfully launched
        assertEquals("Robot Robot1 launched successfully at position (0,0)", result);
    }

    @AfterEach
    void tearDown() {
        // Cleanup after each test
        launchCommand = null;
    }
}
