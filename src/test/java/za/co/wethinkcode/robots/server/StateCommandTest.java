package za.co.wethinkcode.robots.server;

import org.junit.jupiter.api.*;
import org.mockito.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class StateCommandTest {

    @Mock private Robot mockRobot;

    private StateCommand stateCommand;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this); // Initializes the mock objects
        stateCommand = new StateCommand();
    }

    @Test
    void testExecute() {
        // Simulate robot's state using Mockito
        when(mockRobot.getX()).thenReturn(5);
        when(mockRobot.getY()).thenReturn(10);
        when(mockRobot.getDirection()).thenReturn("North");

        // Execute the StateCommand
        String result = stateCommand.execute(null, mockRobot);  // The world argument is not used here

        // Verify the expected output format and values
        assertEquals("State: \n  Position: (5,10)\n  Direction: North\n  Shield: 5\n  Shots: 10\n  Status: NORMAL", result);
    }

    @AfterEach
    void tearDown() {
        // Cleanup after each test
        stateCommand = null;
    }
}

