package za.co.wethinkcode.robots.server;

import java.util.HashMap;
import java.util.Map;

/**
 * this class Implements the launch command for creating new robots in the simulation.
 * It's responsible for creating and adding new robots to the world with unique names
 */
public class LaunchCommand implements Command {
    private final String name;

    /**
     * Creates a new launch command for a robot with the specified name.
     * @param name The name for the new robot
     */
    public LaunchCommand(String name) {
        this.name = name;
    }

    /**
     * Executes the launch command to create a new robot in the world.
     * It returns a string message indicating success or failure
     */
    @Override
    public String execute(World world, Robot robot) {
        try {
            // If robot is null, it means a new robot is being launched
            if (robot == null) {
                // Check if a robot with this name already exists
                if (world.getRobot(name) != null) {
                    return za.co.wethinkcode.robots.protocol.Response.createErrorResponse(
                            "Robot " + name + " already exists.").toJson();
                }

                // Try to find a valid position for the robot
                // First try the origin (0,0)
                Robot newRobot = new Robot(name, 0, 0);

                if (world.addRobot(newRobot)) {
                    Map<String, Object> data = new HashMap<>();
                    data.put("message", "Robot " + name + " launched successfully at position (0,0)");
                    data.put("position", new int[]{0, 0});
                    return za.co.wethinkcode.robots.protocol.Response.createSuccessResponse(data, newRobot).toJson();
                }

                // If origin is invalid, try some alternative positions
                int[][] alternativePositions = {
                        {5, 5}, {-5, 5}, {5, -5}, {-5, -5},
                        {10, 0}, {-10, 0}, {0, 10}, {0, -10}
                };

                for (int[] pos : alternativePositions) {
                    newRobot = new Robot(name, pos[0], pos[1]);
                    if (world.addRobot(newRobot)) {
                        Map<String, Object> data = new HashMap<>();
                        data.put("message", "Robot " + name + " launched successfully at position (" + pos[0] + "," + pos[1] + ")");
                        data.put("position", new int[]{pos[0], pos[1]});
                        return za.co.wethinkcode.robots.protocol.Response.createSuccessResponse(data, newRobot).toJson();
                    }
                }

                // If all positions failed, try a random position as a last resort
                for (int attempt = 0; attempt < 10; attempt++) {
                    int x = (int) (Math.random() * 200) - 100; // Random between -100 and 100
                    int y = (int) (Math.random() * 400) - 200; // Random between -200 and 200

                    newRobot = new Robot(name, x, y);
                    if (world.addRobot(newRobot)) {
                        Map<String, Object> data = new HashMap<>();
                        data.put("message", "Robot " + name + " launched successfully at position (" + x + "," + y + ")");
                        data.put("position", new int[]{x, y});
                        return za.co.wethinkcode.robots.protocol.Response.createSuccessResponse(data, newRobot).toJson();
                    }
                }

                // If all attempts failed
                return za.co.wethinkcode.robots.protocol.Response.createErrorResponse(
                        "Could not launch robot " + name + ". All positions are invalid.").toJson();
            }

            // If robot is not null, it means a robot with this name already exists
            return za.co.wethinkcode.robots.protocol.Response.createErrorResponse(
                    "Robot " + name + " already exists.").toJson();
        } catch (Exception e) {
            return za.co.wethinkcode.robots.protocol.Response.createErrorResponse(
                    "Error launching robot: " + e.getMessage()).toJson();
        }
    }
}


