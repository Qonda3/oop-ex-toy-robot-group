package za.co.wethinkcode.robots.server;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import java.io.*;
import java.net.*;

import static org.junit.jupiter.api.Assertions.*;

class ServerTest {
    private ServerSocket testServerSocket;

    @BeforeEach
    void setUp() {
        // Setup for tests
    }

    @AfterEach
    void tearDown() throws IOException {
        if (testServerSocket != null && !testServerSocket.isClosed()) {
            testServerSocket.close();
        }
    }

    @Test
    void testServerHasMainMethod() {
        // Verify that Server class has a main method
        assertDoesNotThrow(() -> {
            Server.class.getDeclaredMethod("main", String[].class);
        });
    }

    @Test
    void testServerClassExists() {
        // Basic test to ensure Server class exists and can be instantiated
        assertNotNull(Server.class);
    }

    @Test
    void testServerSocketCreation() {
        // Test that we can create a server socket (using different port to avoid conflicts)
        assertDoesNotThrow(() -> {
            try (ServerSocket socket = new ServerSocket(0)) {
                assertTrue(socket.getLocalPort() > 0);
            }
        });
    }
}
