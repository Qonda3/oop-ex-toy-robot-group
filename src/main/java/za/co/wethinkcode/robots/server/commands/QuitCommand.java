package za.co.wethinkcode.robots.server.commands;

import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.world.World;

import java.util.HashMap;
import java.util.Map;
/**
 * Handles the quit command when a robot wants to disconnect from the server.
 */

public class QuitCommand implements Command {
    /**
     * Executes the quit command and sends a goodbye message.
     */
    @Override
    public String execute(World world, Robot robot) {
        try {
            Map<String, Object> data = new HashMap<>();
            data.put("message", "Goodbye!");

            return za.co.wethinkcode.robots.protocol.Response.createSuccessResponse(data, robot).toJson();
        } catch (Exception e) {
            try {
                return za.co.wethinkcode.robots.protocol.Response.createErrorResponse(
                        "Error processing quit command: " + e.getMessage()).toJson();
            } catch (Exception ex) {
                return "{\"result\":\"ERROR\",\"data\":{\"message\":\"Internal server error\"}}";
            }
        }
    }
}
