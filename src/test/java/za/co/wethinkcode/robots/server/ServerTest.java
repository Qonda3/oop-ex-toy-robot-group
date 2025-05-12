import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import za.co.wethinkcode.robots.server.*;

import java.io.*;
import java.lang.reflect.Method;
import java.net.ServerSocket;

import static org.junit.jupiter.api.Assertions.*;

public class ServerTest {

    private World world;
    private ServerSocket dummySocket;

    @BeforeEach
    public void setup() throws IOException {
        world = new World();
        dummySocket = new ServerSocket(0); // Bind to any free port for test
    }

    @Test
    public void testHandleServerConsoleQuitCommand() throws Exception {
        // Simulate user typing "quit"
        String simulatedInput = "quit\n";
        InputStream testInput = new ByteArrayInputStream(simulatedInput.getBytes());
        System.setIn(testInput); // Temporarily override System.in

        // Use reflection to invoke private method
        Method method = Server.class.getDeclaredMethod("handleServerConsole", World.class, ServerSocket.class);
        method.setAccessible(true);

        Thread consoleThread = new Thread(() -> {
            try {
                method.invoke(null, world, dummySocket);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        consoleThread.start();
        consoleThread.join(1000); // Wait for 1s to let the console command process

        assertTrue(dummySocket.isClosed(), "Server socket should be closed after quit command.");
    }

    @Test
    public void test
