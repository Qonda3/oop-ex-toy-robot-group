package za.co.wethinkcode.robots.server;

import java.util.HashMap;
import java.util.Map;

/**
 * Implements the forward and back commands for moving robots in the simulation.
 */
public class MovementCommand implements Command {
    private final String direction;
    private final int steps;

    /**
     * Creates a new movement command with the specified direction and steps.
     *
     * @param direction The direction to move ("forward" or "back")
     * @param steps     The number of steps to move
     */
    public MovementCommand(String direction, int steps) {
        this.direction = direction;
        this.steps = steps;
    }

    /**
     * Executes the movement command and returns the result.
     *
     * @param world The world containing all objects
     * @param robot The robot to move
     * @return A message indicating the result of the movement
     */
    @Override
    public String execute(World world, Robot robot) {
        Map<String, Object> data = new HashMap<>();

        // Determine the actual steps based on direction
        int actualSteps = direction.equals("forward") ? steps : -steps;

        // Try to update the robot's position
        boolean moved = robot.updatePosition(actualSteps);

        if (moved) {
            data.put("message", "Done");
        } else {
            data.put("message", "Obstructed");
        }

        try {
            return new za.co.wethinkcode.robots.protocol.Response("OK", data, null).toJson();
        } catch (Exception e) {
            return "Error creating response: " + e.getMessage();
        }
    }
}

