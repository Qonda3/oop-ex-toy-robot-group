import org.junit.jupiter.api.Test;
import za.co.wethinkcode.robots.server.*;

import java.io.*;
import java.net.Socket;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

public class SimpleServerTest {

    /**
     * Custom Socket mock that wraps piped input/output streams
     */
    class MockSocket extends Socket {
        private final PipedInputStream inputFromClient = new PipedInputStream();
        private final PipedOutputStream outputToServer = new PipedOutputStream();

        private final PipedInputStream inputFromServer = new PipedInputStream();
        private final PipedOutputStream outputToClient = new PipedOutputStream();
