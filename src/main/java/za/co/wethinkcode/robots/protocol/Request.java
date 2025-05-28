package za.co.wethinkcode.robots.protocol;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a request message from the client to the server.
 */
public class Request {
    private final String robot;
    private final String command;
    private final List<Object> arguments;

    /**
     * Creates a new Request with the specified robot name, command, and arguments.
     *
     * @param robot     The name of the robot
     * @param command   The command to execute
     * @param arguments The arguments for the command
     */
    public Request(String robot, String command, List<Object> arguments) {
        this.robot = robot;
        this.command = command;
        this.arguments = arguments != null ? arguments : new ArrayList<>();
    }

    /**
     * Parses a JSON string into a Request object.
     *
     * @param jsonString The JSON string to parse
     * @return The parsed Request object
     * @throws Exception If the JSON string is invalid
     */
    public static Request fromJson(String jsonString) throws Exception {
        JSONObject json = new JSONObject(jsonString);

        String robot = json.getString("robot");
        String command = json.getString("command");

        List<Object> arguments = new ArrayList<>();
        if (json.has("arguments")) {
            JSONArray args = json.getJSONArray("arguments");
            for (int i = 0; i < args.length(); i++) {
                arguments.add(args.get(i));
            }
        }

        return new Request(robot, command, arguments);
    }

    /**
     * Converts this Request object to a JSON string.
     *
     * @return The JSON string representation of this Request
     */
    public String toJson() {
        JSONObject json = new JSONObject();
        json.put("robot", robot);
        json.put("command", command);
        json.put("arguments", arguments);
        return json.toString();
    }

    /**
     * Gets the name of the robot.
     *
     * @return The robot name
     */
    public String getRobot() {
        return robot;
    }

    /**
     * Gets the command to execute.
     *
     * @return The command
     */
    public String getCommand() {
        return command;
    }

    /**
     * Gets the arguments for the command.
     *
     * @return The arguments
     */
    public List<Object> getArguments() {
        return arguments;
    }

    /**
     * Gets an argument at the specified index as a string.
     *
     * @param index The index of the argument
     * @return The argument as a string
     */
    public String getArgumentAsString(int index) {
        if (index >= arguments.size()) {
            return null;
        }
        Object arg = arguments.get(index);
        return arg != null ? arg.toString() : null;
    }

    /**
     * Gets an argument at the specified index as an integer.
     *
     * @param index The index of the argument
     * @return The argument as an integer
     * @throws NumberFormatException If the argument cannot be converted to an integer
     */
    public Integer getArgumentAsInt(int index) {
        if (index >= arguments.size()) {
            return null;
        }
        Object arg = arguments.get(index);
        if (arg instanceof Integer) {
            return (Integer) arg;
        } else if (arg instanceof Number) {
            return ((Number) arg).intValue();
        } else if (arg instanceof String) {
            return Integer.parseInt((String) arg);
        }
        return null;
    }
}


