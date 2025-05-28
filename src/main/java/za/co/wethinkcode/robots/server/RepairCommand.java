package za.co.wethinkcode.robots.server;

import java.util.HashMap;
import java.util.Map;

/**
 * Implements the repair command for repairing a robot's shields.
 */
public class RepairCommand implements Command {
    /**
     * Executes the repair command and returns the result.
     *
     * @param world The world containing all objects
     * @param robot The robot to repair
     * @return A message indicating the result of the repair
     */
    @Override
    public String execute(World world, Robot robot) {
        // Set the robot's status to repairing
        robot.setRepairing(true);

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
