package za.co.wethinkcode.robots.server.commands;

import za.co.wethinkcode.robots.server.world.World;
import za.co.wethinkcode.robots.server.robots.Robot;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents a command to move the robot backward in the opposite direction
 * it is currently facing, by a specified number of steps.
 */
public class BackCommand implements Command {
    private final int steps;

    public BackCommand(int steps) {
        this.steps = steps;
    }

    @Override
    public String execute(World world, Robot robot) {
        try {
            Map<String, Object> data = new HashMap<>();

            // Update robot timers first
            world.updateRobotTimers();

            // Check if robot is destroyed
            if (robot.isDestroyed()) {
                data.put("message", "Robot is destroyed and cannot move");
                return new za.co.wethinkcode.robots.protocol.Response("ERROR", data, null).toJson();
            }

            // Check if robot is reloading or repairing
            if (robot.isReloading()) {
                data.put("message", "Cannot move while reloading");
                return new za.co.wethinkcode.robots.protocol.Response("ERROR", data, null).toJson();
            }

            if (robot.isRepairing()) {
                data.put("message", "Cannot move while repairing");
                return new za.co.wethinkcode.robots.protocol.Response("ERROR", data, null).toJson();
            }

            // Try to update the robot's position (negative steps for backward)
            boolean moved = robot.updatePosition(-steps, world);

            if (moved) {
                if (robot.isDestroyed()) {
                    data.put("message", "Robot fell into bottomless pit and was destroyed!");
                } else {
                    data.put("message", "Done");
                }
                robot.updateHistory("back " + steps);
            } else {
                data.put("message", "Obstructed");
            }

            return new za.co.wethinkcode.robots.protocol.Response("OK", data, null).toJson();
        } catch (Exception e) {
            return "Error creating response: " + e.getMessage();
        }
    }
}
