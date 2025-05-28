package za.co.wethinkcode.robots.server.commands;

import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.world.World;

import java.util.HashMap;
import java.util.Map;

/**
 * Implements the repair command for repairing a robot's shields.
 */
public class RepairCommand implements Command {
    @Override
    public String execute(World world, Robot robot) {
        try {
            Map<String, Object> data = new HashMap<>();

            // Update robot timers first
            world.updateRobotTimers();

            // Check if robot is destroyed
            if (robot.isDestroyed()) {
                data.put("message", "Robot is destroyed and cannot repair");
                return new za.co.wethinkcode.robots.protocol.Response("ERROR", data, null).toJson();
            }

            // Check if robot is already repairing
            if (robot.isRepairing()) {
                data.put("message", "Already repairing");
                return new za.co.wethinkcode.robots.protocol.Response("OK", data, null).toJson();
            }

            // Check if robot is reloading
            if (robot.isReloading()) {
                data.put("message", "Cannot repair while reloading");
                return new za.co.wethinkcode.robots.protocol.Response("ERROR", data, null).toJson();
            }

            // Check if shield is already at maximum
            if (robot.getShieldStrength() >= robot.getMaxShieldStrength()) {
                data.put("message", "Shield already at maximum strength");
                return new za.co.wethinkcode.robots.protocol.Response("OK", data, null).toJson();
            }

            // Start repairing
            robot.setRepairing(true);
            data.put("message", "Repairing shields for " + world.getRepairTime() + " seconds");

            return new za.co.wethinkcode.robots.protocol.Response("OK", data, null).toJson();
        } catch (Exception e) {
            return "{\"result\":\"ERROR\",\"data\":{\"message\":\"Internal server error\"}}";
        }
    }
}
