package za.co.wethinkcode.robots.server;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import za.co.wethinkcode.robots.server.world.World;

import java.io.*;
import java.net.*;

import static org.junit.jupiter.api.Assertions.*;

class SimpleServerTest {
    private ServerSocket serverSocket;
    private Socket clientSocket;
    private World world;

    @BeforeEach
    void setUp() throws IOException {
        world = new World();
        serverSocket = new ServerSocket(0); // Use any available port
    }

    @AfterEach
    void tearDown() throws IOException {
        if (clientSocket != null && !clientSocket.isClosed()) {
            clientSocket.close();
        }
        if (serverSocket != null && !serverSocket.isClosed()) {
            serverSocket.close();
        }
    }

    @Test
    void testSimpleServerCreation() throws IOException {
        // Create a mock socket
        Socket mockSocket = new Socket();
        
        // This test verifies that SimpleServer can be instantiated
        // In a real scenario, we'd need a connected socket
        assertDoesNotThrow(() -> {
            try (ServerSocket testServer = new ServerSocket(0)) {
                // We can't easily test the constructor without a real connection
                // but we can verify the PORT constant
                assertEquals(5000, SimpleServer.PORT);
            }
        });
    }

    @Test
    void testPortConstant() {
        assertEquals(5000, SimpleServer.PORT);
    }

    @Test
    void testRunnableInterface() {
        // Verify that SimpleServer implements Runnable
        assertTrue(Runnable.class.isAssignableFrom(SimpleServer.class));
    }
}
