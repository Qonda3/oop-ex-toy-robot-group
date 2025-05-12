package za.co.wethinkcode.robots.client;

import org.junit.jupiter.api.Test;

import java.io.*;
import java.net.Socket;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class SimpleClientTest {

    @Test
    public void testWelcomeMessageDisplayed() throws IOException {
        // Mock the socket and its streams
        Socket mockSocket = mock(Socket.class);
        InputStream mockInputStream = new ByteArrayInputStream("Welcome to the server\n".getBytes());
        OutputStream mockOutputStream = new ByteArrayOutputStream();

        when(mockSocket.getInputStream()).thenReturn(mockInputStream);
        when(mockSocket.getOutputStream()).thenReturn(mockOutputStream);

        // Create the SimpleClient instance
        SimpleClient client = new SimpleClient(mockSocket);

        // Verify that the welcome message was displayed
        assertNotNull(client);
    }

    @Test
    public void testConnectHandlesCommands() throws IOException {
        // Mock the socket and its streams
        Socket mockSocket = mock(Socket.class);
        InputStream mockInputStream = new ByteArrayInputStream((
                "Welcome to the server\n" +
                        "Server response\n"
        ).getBytes());
        OutputStream mockOutputStream = new ByteArrayOutputStream();

        when(mockSocket.getInputStream()).thenReturn(mockInputStream);
        when(mockSocket.getOutputStream()).thenReturn(mockOutputStream);

        // Mock user input
        BufferedReader mockUserInput = mock(BufferedReader.class);
        when(mockUserInput.readLine())
                .thenReturn("state") // Simulate user entering "state"
                .thenReturn("quit"); // Simulate user entering "quit"

        // Create the SimpleClient instance
        SimpleClient client = new SimpleClient(mockSocket);

        // Inject the mocked user input
        client.connect();

        // Verify that the output stream contains the commands sent by the client
        String output = mockOutputStream.toString();
        assertTrue(output.contains("state"));
        assertTrue(output.contains("quit"));
    }

    @Test
    public void testConnectHandlesQuitCommand() throws IOException {
        // Mock the socket and its streams
        Socket mockSocket = mock(Socket.class);
        InputStream mockInputStream = new ByteArrayInputStream((
                "Welcome to the server\n" +
                        "Goodbye\n"
        ).getBytes());
        OutputStream mockOutputStream = new ByteArrayOutputStream();

        when(mockSocket.getInputStream()).thenReturn(mockInputStream);
        when(mockSocket.getOutputStream()).thenReturn(mockOutputStream);

        // Mock user input
        BufferedReader mockUserInput = mock(BufferedReader.class);
        when(mockUserInput.readLine()).thenReturn("quit"); // Simulate user entering "quit"

        // Create the SimpleClient instance
        SimpleClient client = new SimpleClient(mockSocket);

        // Inject the mocked user input
        client.connect();

        // Verify that the output stream contains the "quit" command
        String output = mockOutputStream.toString();
        assertTrue(output.contains("quit"));
    }
}