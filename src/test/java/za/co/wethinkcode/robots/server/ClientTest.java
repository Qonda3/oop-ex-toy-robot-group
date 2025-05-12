import org.junit.jupiter.api.Test;
import za.co.wethinkcode.robots.client.Client;
import za.co.wethinkcode.robots.client.SimpleClient;

import java.io.IOException;
import java.net.Socket;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ClientTest {

    @Test
    public void testClientConnectionFailureHandledGracefully() {
        // Override the PORT in SimpleClient to an invalid one to simulate failure
        int invalidPort = 9999;
        try {
            Socket socket = mock(Socket.class);
            doThrow(new IOException("Simulated connection failure
