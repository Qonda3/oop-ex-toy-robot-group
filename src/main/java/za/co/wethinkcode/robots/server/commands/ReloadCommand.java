package za.co.wethinkcode.robots.server.commands;

import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.world.World;

import java.util.HashMap;
import java.util.Map;

/**
 * Implements the reload command for reloading a robot's weapons.
 */
public class ReloadCommand implements Command {
    @Override
    public String execute(World world, Robot robot) {
        try {
            Map<String, Object> data = new HashMap<>();


            world.updateRobotTimers();

            if (robot.isDestroyed()) {
                data.put("message", "Robot is destroyed and cannot reload");
                return new za.co.wethinkcode.robots.protocol.Response("ERROR", data, null).toJson();
            }


            if (robot.isReloading()) {
                data.put("message", "Already reloading");
                return new za.co.wethinkcode.robots.protocol.Response("OK", data, null).toJson();
            }


            if (robot.isRepairing()) {
                data.put("message", "Cannot reload while repairing");
                return new za.co.wethinkcode.robots.protocol.Response("ERROR", data, null).toJson();
            }


            if (robot.getShots() >= robot.getMaxShots()) {
                data.put("message", "Already at maximum shots");
                return new za.co.wethinkcode.robots.protocol.Response("OK", data, null).toJson();
            }


            robot.setReloading(true);
            data.put("message", "Reloading for " + world.getReloadTime() + " seconds");

            return new za.co.wethinkcode.robots.protocol.Response("OK", data, null).toJson();
        } catch (Exception e) {
            return "{\"result\":\"ERROR\",\"data\":{\"message\":\"Internal server error\"}}";
        }
    }
}
