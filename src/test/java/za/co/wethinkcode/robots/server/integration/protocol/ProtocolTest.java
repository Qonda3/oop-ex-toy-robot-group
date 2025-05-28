package za.co.wethinkcode.robots.protocol;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * TDD Story Chapter 7: "The Communication Protocol"
 *
 * For client-server communication, we needed a robust protocol.
 * These tests drove the implementation of Request and Response classes.
 */
class ProtocolTest {

    @Test
    @DisplayName("Story: The Message - Request creation and serialization")
    void testRequestCreation() {
        // Given: A request with robot name, command, and arguments
        Request request = new Request("TestBot", "launch", Arrays.asList("SNIPER"));

        // When & Then: Request should have correct properties
        assertEquals("TestBot", request.getRobot());
        assertEquals("launch", request.getCommand());
        assertEquals(1, request.getArguments().size());
        assertEquals("SNIPER", request.getArgumentAsString(0));
    }

