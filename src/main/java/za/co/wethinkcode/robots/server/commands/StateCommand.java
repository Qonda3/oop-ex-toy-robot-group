package za.co.wethinkcode.robots.server.commands;

import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.world.World;

import java.util.HashMap;
import java.util.Map;

/**
 * Implements the "state" command that reports a robot's current status and attributes.
 */
public class StateCommand implements Command {

    @Override
    public String execute(World world, Robot robot) {
        try {
            // Update robot timers first
            world.updateRobotTimers();

            // Create an empty data map since state command only returns state
            Map<String, Object> data = new HashMap<>();

            // Add destruction status if robot is destroyed
            if (robot.isDestroyed()) {
                data.put("message", "Robot is destroyed");
            }

            // The state will be automatically added by createSuccessResponse
            return za.co.wethinkcode.robots.protocol.Response.createSuccessResponse(data, robot).toJson();
        } catch (Exception e) {
            try {
                return za.co.wethinkcode.robots.protocol.Response.createErrorResponse(
                        "Error processing state command: " + e.getMessage()).toJson();
            } catch (Exception ex) {
                return "{\"result\":\"ERROR\",\"data\":{\"message\":\"Internal server error\"}}";
            }
        }
    }
}
