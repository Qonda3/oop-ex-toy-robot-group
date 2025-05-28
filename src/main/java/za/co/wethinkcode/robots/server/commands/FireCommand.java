package za.co.wethinkcode.robots.server.commands;

import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.world.World;

import java.util.HashMap;
import java.util.Map;

public class FireCommand implements Command {
    @Override
    public String execute(World world, Robot robot) {
        try {
            Map<String, Object> data = new HashMap<>();

            // Update robot timers first
            world.updateRobotTimers();

            // Check if robot is destroyed
            if (robot.isDestroyed()) {
                data.put("message", "Robot is destroyed and cannot fire");
                return new za.co.wethinkcode.robots.protocol.Response("ERROR", data, null).toJson();
            }

            // Check if robot is reloading or repairing
            if (robot.isReloading()) {
                data.put("message", "Cannot fire while reloading");
                return new za.co.wethinkcode.robots.protocol.Response("ERROR", data, null).toJson();
            }

            if (robot.isRepairing()) {
                data.put("message", "Cannot fire while repairing");
                return new za.co.wethinkcode.robots.protocol.Response("ERROR", data, null).toJson();
            }

            if (robot.getShots() <= 0) {
                data.put("message", "No shots left");
                return new za.co.wethinkcode.robots.protocol.Response("OK", data, null).toJson();
            }

            // Fire the weapon and get result
            boolean fired = robot.fire();
            if (!fired) {
                data.put("message", "Cannot fire");
                return new za.co.wethinkcode.robots.protocol.Response("ERROR", data, null).toJson();
            }

            // Process the shot through the world
            String result = world.fireShot(robot);
            data.put("message", result);

            // Clean up any destroyed robots
            world.removeDestroyedRobots();

            return new za.co.wethinkcode.robots.protocol.Response("OK", data, null).toJson();
        } catch (Exception e) {
            return "{\"result\":\"ERROR\",\"data\":{\"message\":\"Internal server error\"}}";
        }
    }
}
