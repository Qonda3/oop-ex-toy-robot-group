package za.co.wethinkcode.robots.server.commands;

import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.world.World;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

/**
 * Implements the look command for robots in the simulation.
 * This command allows a robot to see what objects are visible in its line of sight.
 * The robot can only see in the four cardinal directions (NORTH, SOUTH, EAST, WEST).
 */
public class LookCommand implements Command {
    /**
     * Executes the look command and returns what the robot can see.
     * @param world The world containing all objects
     * @param robot The robot performing the look command
     * @return A formatted string describing what the robot can see
     */
    @Override
    public String execute(World world, Robot robot) {
        // Call the world's look method to get objects visible to the robot
        List<String> visibleObjects = world.look(robot);

        try {
            // Create response data
            Map<String, Object> data = new HashMap<>();
            List<Map<String, Object>> objects = new ArrayList<>();

            // Process each visible object
            for (String objectDesc : visibleObjects) {
                Map<String, Object> object = new HashMap<>();

                // Parse the object description
                // Example: "MOUNTAIN at position (0,5) 3 steps NORTH"
                String[] parts = objectDesc.split(" ");

                String type;
                if (objectDesc.startsWith("MOUNTAIN")) {
                    type = "MOUNTAIN";
                } else if (objectDesc.startsWith("LAKE")) {
                    type = "LAKE";
                } else if (objectDesc.startsWith("BOTTOMLESS_PIT")) {
                    type = "BOTTOMLESS_PIT";
                } else if (objectDesc.startsWith("Robot")) {
                    type = "ROBOT";
                } else if (objectDesc.startsWith("Edge")) {
                    type = "EDGE";
                } else {
                    // For any other obstacle types, try to extract from the description
                    type = "UNKNOWN";
                }

                // Find the direction and distance
                String direction = parts[parts.length - 1];
                int distance = Integer.parseInt(parts[parts.length - 3]);

                object.put("type", type);
                object.put("direction", direction);
                object.put("distance", distance);

                objects.add(object);
            }

            data.put("objects", objects);

            return za.co.wethinkcode.robots.protocol.Response.createSuccessResponse(data, robot).toJson();
        } catch (Exception e) {
            try {
                return za.co.wethinkcode.robots.protocol.Response.createErrorResponse(
                        "Error processing look command: " + e.getMessage()).toJson();
            } catch (Exception ex) {
                return "{\"result\":\"ERROR\",\"data\":{\"message\":\"Internal server error\"}}";
            }
        }
    }
}
