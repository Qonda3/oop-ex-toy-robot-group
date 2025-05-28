package za.co.wethinkcode.robots.server;

import java.util.HashMap;
import java.util.Map;

/**
 * Implements the reload command for reloading a robot's weapons.
 */
public class ReloadCommand implements Command {
    /**
     * Executes the reload command and returns the result.
     *
     * @param world The world containing all objects
     * @param robot The robot to reload
     * @return A message indicating the result of the reload
     */
    @Override
    public String execute(World world, Robot robot) {
        // Set the robot's status to reloading
        robot.setReloading(true);

        // Create the response data
        Map<String, Object> data = new HashMap<>();
        data.put("message", "Done");

        try {
            return new za.co.wethinkcode.robots.protocol.Response("OK", data, null).toJson();
        } catch (Exception e) {
            return "Error creating response: " + e.getMessage();
        }
    }
}

