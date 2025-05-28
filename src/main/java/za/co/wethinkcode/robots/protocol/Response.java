package za.co.wethinkcode.robots.protocol;

import org.json.JSONObject;
import za.co.wethinkcode.robots.server.basic.Position;
import za.co.wethinkcode.robots.server.robots.Robot;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * Represents a response message from the server to the client.
 */
public class Response {
    private final String result;
    private final Map<String, Object> data;
    private Map<String, Object> state;

    /**
     * Creates a new Response with the specified result and data.
     *
     * @param result The result of the command (OK or ERROR)
     * @param data   The data for the response
     */
    public Response(String result, Map<String, Object> data) {
        this.result = result;
        this.data = data != null ? data : new HashMap<>();
    }

    /**
     * Creates a new Response with the specified result, data, and state.
     *
     * @param result The result of the command (OK or ERROR)
     * @param data   The data for the response
     * @param state  The state information for the robot
     */
    public Response(String result, Map<String, Object> data, Map<String, Object> state) {
        this.result = result;
        this.data = data != null ? data : new HashMap<>();
        this.state = state;
    }

    /**
     * Creates a new successful response with the specified data and robot state.
     *
     * @param data  The data for the response
     * @param robot The robot to get state information from
     * @return The created Response
     */
    public static Response createSuccessResponse(Map<String, Object> data, Robot robot) {
        if (robot == null) {
            return new Response("OK", data);
        }

        Map<String, Object> state = new HashMap<>();
        Position position = robot.getPosition();
        state.put("position", new int[]{position.getX(), position.getY()});
        state.put("direction", robot.getCurrentDirection().toString());

        // Enhanced state with combat information
        state.put("shields", robot.getShieldStrength());
        state.put("shots", robot.getShots());

        // Status based on current robot state
        String status = "NORMAL";
        if (robot.isDestroyed()) {
            status = "DESTROYED";
        } else if (robot.isReloading()) {
            status = "RELOAD";
        } else if (robot.isRepairing()) {
            status = "REPAIR";
        }
        state.put("status", status);

        return new Response("OK", data, state);
    }

    /**
     * Creates a new error response with the specified error message.
     *
     * @param message The error message
     * @return The created Response
     */
    public static Response createErrorResponse(String message) {
        Map<String, Object> data = new HashMap<>();
        data.put("message", message);
        return new Response("ERROR", data);
    }

    /**
     * Parses a JSON string into a Response object.
     *
     * @param jsonString The JSON string to parse
     * @return The parsed Response object
     * @throws Exception If the JSON string is invalid
     */
    public static Response fromJson(String jsonString) throws Exception {
        JSONObject json = new JSONObject(jsonString);

        String result = json.getString("result");

        Map<String, Object> data = new HashMap<>();
        if (json.has("data")) {
            JSONObject dataJson = json.getJSONObject("data");
            Iterator<String> keys = dataJson.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                data.put(key, dataJson.get(key));
            }
        }

        Map<String, Object> state = null;
        if (json.has("state")) {
            state = new HashMap<>();
            JSONObject stateJson = json.getJSONObject("state");
            Iterator<String> keys = stateJson.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                state.put(key, stateJson.get(key));
            }
        }

        return new Response(result, data, state);
    }

    /**
     * Converts this Response object to a JSON string.
     *
     * @return The JSON string representation of this Response
     */
    public String toJson() {
        JSONObject json = new JSONObject();
        json.put("result", result);
        json.put("data", data);
        if (state != null) {
            json.put("state", state);
        }
        return json.toString();
    }

    /**
     * Gets the result of the command.
     *
     * @return The result (OK or ERROR)
     */
    public String getResult() {
        return result;
    }

    /**
     * Gets the data for the response.
     *
     * @return The data
     */
    public Map<String, Object> getData() {
        return data;
    }

    /**
     * Gets the state information for the robot.
     *
     * @return The state
     */
    public Map<String, Object> getState() {
        return state;
    }

    /**
     * Sets the state information for the robot.
     *
     * @param state The state
     */
    public void setState(Map<String, Object> state) {
        this.state = state;
    }
}
