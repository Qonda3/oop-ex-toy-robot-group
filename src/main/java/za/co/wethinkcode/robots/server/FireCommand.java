package za.co.wethinkcode.robots.server;

import za.co.wethinkcode.robots.protocol.Response;

import java.util.HashMap;
import java.util.Map;

public class FireCommand  implements Command {
    @Override
    public String execute(World world, Robot robot) {
        try {
            Map<String, Object> data = new HashMap<>();

            if (robot.getShots() <= 0) {
                data.put("message", "No shots left");
                return za.co.wethinkcode.robots.protocol.Response.createSuccessResponse(data, robot).toJson();
            }

            // Fire the weapon
            robot.fire();

            // For now, we'll just simulate a miss
            // In a real implementation, you would check if the shot hit anything
            data.put("message", "Miss");

            return za.co.wethinkcode.robots.protocol.Response.createSuccessResponse(data, robot).toJson();
        } catch (Exception e) {
            try {
                return za.co.wethinkcode.robots.protocol.Response.createErrorResponse(
                        "Error processing fire command: " + e.getMessage()).toJson();
            } catch (Exception ex) {
                return "{\"result\":\"ERROR\",\"data\":{\"message\":\"Internal server error\"}}";
            }
        }
    }
}