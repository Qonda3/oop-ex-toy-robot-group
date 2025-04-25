package za.co.wethinkcode.robots.server;

import org.junit.jupiter.api.*;
import org.mockito.*;

import java.util.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class LookCommandTest {

    @Mock private World mockWorld;
    @Mock private Robot mockRobot;

    private LookCommand lookCommand;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this); // Initializes the mock objects
        lookCommand = new LookCommand();
    }

    @Test
    void testExecute_withVisibleObjects() {
        // Simulate a list of visible objects
        List<String> visibleObjects = Arrays.asList("Rock", "Tree", "Robot");

        // Mock the world's look() method to return visible objects
        when(mockWorld.look(mockRobot)).thenReturn(visibleObjects);

        // Execute the LookCommand
        String result = lookCommand.execute(mockWorld, mockRobot);

        // Verify the expected result
        assertTrue(result.contains("I can see:"));
        assertTrue(result.contains("Rock"));
        assertTrue(result.contains("Tree"));
        assertTrue(result.contains("Robot"));
    }

    @Test
    void testExecute_noVisibleObjects() {
        // Simulate an empty list (no visible objects)
        List<String> visibleObjects = Collections.emptyList();

        // Mock the world's look() method to return no visible objects
        when(mockWorld.look(mockRobot)).thenReturn(visibleObjects);

        // Execute the LookCommand
        String result = lookCommand.execute(mockWorld, mockRobot);

        // Verify the expected result
        assertTrue(result.contains("I can see:"));
        assertTrue(result.contains("Nothing"));
    }

    @Test
    void testExecute_emptyWorld() {
        // Simulate an empty list (no visible objects)
        List<String> visibleObjects = Collections.emptyList();

        // Mock the world's look() method to return an empty list
        when(mockWorld.look(mockRobot)).thenReturn(visibleObjects);

        // Execute the LookCommand
        String result = lookCommand.execute(mockWorld, mockRobot);

        // Verify that the output contains "Nothing"
        assertEquals("I can see:\n  Nothing", result);
    }

    @AfterEach
    void tearDown() {
        // Cleanup after each test
        lookCommand = null;
    }
}
