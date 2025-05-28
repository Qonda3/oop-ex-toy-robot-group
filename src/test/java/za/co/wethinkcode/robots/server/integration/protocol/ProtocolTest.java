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

    @Test
    @DisplayName("Story: The Transmission - Request JSON serialization")
    void testRequestSerialization() throws Exception {
        // Given: A request object
        Request request = new Request("Sniper1", "forward", Arrays.asList(5));

        // When: We serialize to JSON
        String json = request.toJson();

        // Then: JSON should contain all fields
        assertTrue(json.contains("\"robot\":\"Sniper1\""));
        assertTrue(json.contains("\"command\":\"forward\""));
        assertTrue(json.contains("\"arguments\":[5]"));
    }


    @Test
    @DisplayName("Story: The Reception - Request JSON deserialization")
    void testRequestDeserialization() throws Exception {
        // Given: A JSON string
        String json = "{\"robot\":\"Tank1\",\"command\":\"turn\",\"arguments\":[\"left\"]}";

        // When: We deserialize from JSON
        Request request = Request.fromJson(json);

        // Then: Request should have correct properties
        assertEquals("Tank1", request.getRobot());
        assertEquals("turn", request.getCommand());
        assertEquals("left", request.getArgumentAsString(0));
    }

    @Test
    @DisplayName("Story: The Reply - Response creation")
    void testResponseCreation() {
        // Given: Response data
        Map<String, Object> data = new HashMap<>();
        data.put("message", "Ready");
        data.put("position", new int[]{0, 0});

        // When: We create a response
        Response response = new Response("OK", data);

        // Then: Response should have correct properties
        assertEquals("OK", response.getResult());
        assertEquals("Ready", response.getData().get("message"));
    }

    @Test
    @DisplayName("Story: The Success - Success response with robot state")
    void testSuccessResponse() {
        // Given: A robot and some data
        za.co.wethinkcode.robots.server.Robot robot =
                new za.co.wethinkcode.robots.server.Robot("TestBot",
                        za.co.wethinkcode.robots.server.RobotType.SCOUT, 5, 5);
        Map<String, Object> data = new HashMap<>();
        data.put("message", "Command executed");

        // When: We create a success response
        Response response = Response.createSuccessResponse(data, robot);

        // Then: Response should include robot state
        assertEquals("OK", response.getResult());
        assertNotNull(response.getState());
        assertTrue(response.getState().containsKey("position"));
        assertTrue(response.getState().containsKey("direction"));
        assertTrue(response.getState().containsKey("shields"));
    }

    @Test
    @DisplayName("Story: The Error - Error response creation")
    void testErrorResponse() {
        // Given: An error message
        String errorMessage = "Invalid command";

        // When: We create an error response
        Response response = Response.createErrorResponse(errorMessage);

        // Then: Response should indicate error
        assertEquals("ERROR", response.getResult());
        assertEquals(errorMessage, response.getData().get("message"));
    }

    @Test
    @DisplayName("Story: The Echo - Response JSON round trip")
    void testResponseSerialization() throws Exception {
        // Given: A response object
        Map<String, Object> data = new HashMap<>();
        data.put("message", "Test message");
        Response original = new Response("OK", data);

        // When: We serialize and deserialize
        String json = original.toJson();
        Response deserialized = Response.fromJson(json);

        // Then: Objects should be equivalent
        assertEquals(original.getResult(), deserialized.getResult());
        assertEquals(original.getData().get("message"),
                deserialized.getData().get("message"));
    }
}

