package za.co.wethinkcode.robots.server;

import java.util.HashMap;
import java.util.Map;

public class QuitCommand implements Command {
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
