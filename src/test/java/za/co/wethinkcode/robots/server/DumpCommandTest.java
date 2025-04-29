package za.co.wethinkcode.robots.server;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import static org.mockito.Mockito.*;
import java.util.Arrays;
import java.util.List;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class DumpCommandTest {

    @Test
    public void testExecute() {
        // Mock Robot object
        Robot mockRobot1 = mock(Robot.class);
        Robot mockRobot2 = mock(Robot.class);

        when(mockRobot1.getName()).thenReturn("Alpha");
        when(mockRobot1.getState()).thenReturn("Active");

        when(mockRobot2.getName()).thenReturn("Beta");
        when(mockRobot2.getState()).thenReturn("Idle");

        // Mock static method Robot.getRobot()
        try (MockedStatic<Robot> mockedStatic = mockStatic(Robot.class)) {
            mockedStatic.when(Robot::getRobot).thenReturn(Arrays.asList(mockRobot1, mockRobot2));

            // Mock target robot
            Robot targetRobot = mock(Robot.class);

            // Capture System.out output
            ByteArrayOutputStream outContent = new ByteArrayOutputStream();
            System.setOut(new PrintStream(outContent));

            DumpCommand command = new DumpCommand();
            boolean result = command.execute(targetRobot);

            // Restore original System.out
            System.setOut(System.out);

            // Verify interaction
            verify(targetRobot).showObstacles();

            // Check printed output
            String output = outContent.toString();
            assertTrue(output.contains("=== Robot Dump ==="));
            assertTrue(output.contains("Name; Alpha"));
            assertTrue(output.contains("State; Active"));
            assertTrue(output.contains("Name; Beta"));
            assertTrue(output.contains("State; Idle"));

            assertTrue(result, "Execute should return true");
        }
    }
}

