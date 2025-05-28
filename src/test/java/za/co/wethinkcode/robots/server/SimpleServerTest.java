package za.co.wethinkcode.robots.server;

import org.junit.jupiter.api.*;
import org.mockito.*;

import java.io.*;
import java.net.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class SimpleServerTest {

    @Mock private Socket mockSocket;
    @Mock private BufferedReader mockReader;
    @Mock private PrintStream mockPrintStream;
    @Mock private World mockWorld;

    private SimpleServer simpleServer;

    @BeforeEach
    void setUp() throws IOException {
        MockitoAnnotations.openMocks(this); // Initializes the mock objects

        // Mock the socket behavior
        when(mockSocket.getInetAddress()).thenReturn(InetAddress.getByName("localhost"));
        when(mockSocket.getOutputStream()).thenReturn(new ByteArrayOutputStream()); // Use ByteArrayOutputStream to capture output
        when(mockSocket.getInputStream()).thenReturn(new ByteArrayInputStream("launch Robot1".getBytes()));

        // Initialize the SimpleServer with the mocked objects
        simpleServer = new SimpleServer(mockSocket, mockWorld);
    }

    @Test
    void testConstructor() throws IOException {
        assertNotNull(simpleServer); // Ensure the server is created correctly
        verify(mockSocket, times(1)).getInetAddress(); // Verify socket behavior
    }

    @Test
    void testRun() throws IOException {
        // Simulate a client sending a message
        String clientMessage = "launch Robot1";
        ByteArrayOutputStream baos = (ByteArrayOutputStream) mockSocket.getOutputStream();
        simpleServer.run(); // Run the server's main loop

        // Verify the server responds as expected
        String response = new String(baos.toByteArray());
        assertTrue(response.contains("Thanks for this message: " + clientMessage)); // Check that server responds with the right message
    }

    @Test
    void testMessageProcessing() throws IOException {
        String clientMessage = "launch Robot1";

        // Simulate the reader returning a message
        when(mockReader.readLine()).thenReturn(clientMessage).thenReturn(null); // Simulate client sending one message and then disconnecting

        // Create a new server instance with the mock inputs
        simpleServer = new SimpleServer(mockSocket, mockWorld);

        // Run the server in a separate thread (since it implements Runnable)
        Thread serverThread = new Thread(simpleServer);
        serverThread.start();

        // Allow the server to process the message
        Thread.sleep(1000);

        // Capture and verify the server's output
        ByteArrayOutputStream baos = (ByteArrayOutputStream) mockSocket.getOutputStream();
        String output = new String(baos.toByteArray());

        assertTrue(output.contains("Thanks for this message: " + clientMessage)); // Ensure correct response is given
    }

    @Test
    void testCloseQuietly() {
        // Test that closeQuietly() does not throw any exceptions
        assertDoesNotThrow(() -> simpleServer.closeQuietly());
    }

    @AfterEach
    void tearDown() throws IOException {
        // Ensure the socket is closed after each test
        simpleServer.closeQuietly();
    }
}

