import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import za.co.wethinkcode.robots.client.SimpleClient;

import java.io.*;
import java.net.Socket;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class SimpleClientTest {

    private Socket mockSocket;
    private ByteArrayInputStream serverInput;
    private ByteArrayOutputStream clientOutput;
    private ByteArrayInputStream userInput;

    @BeforeEach
    public void setUp() throws IOException {
        // Mock socket and streams
        mockSocket = mock(Socket.class);
        clientOutput = new ByteArrayOutputStream();

        // Simulated server response for welcome message
        serverInput

