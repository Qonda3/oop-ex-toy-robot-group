package za.co.wethinkcode.robots.server.commands;

import za.co.wethinkcode.robots.server.world.World;
import za.co.wethinkcode.robots.server.basic.Direction;
import za.co.wethinkcode.robots.server.robots.Robot;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents a command to turn the robot 90 degrees to the left (counter-clockwise).
 */
public class LeftCommand implements Command {

    @Override
    public String execute(World world, Robot robot) {
        try {
            Map<String, Object> data = new HashMap<>();

            // Update robot timers first
            world.updateRobotTimers();

            // Check if robot is destroyed
            if (robot.isDestroyed()) {
                data.put("message", "Robot is destroyed and cannot turn");
                return new za.co.wethinkcode.robots.protocol.Response("ERROR", data, null).toJson();
            }

            // Check if robot is reloading or repairing
            if (robot.isReloading()) {
                data.put("message", "Cannot turn while reloading");
                return new za.co.wethinkcode.robots.protocol.Response("ERROR", data, null).toJson();
            }

            if (robot.isRepairing()) {
                data.put("message", "Cannot turn while repairing");
                return new za.co.wethinkcode.robots.protocol.Response("ERROR", data, null).toJson();
            }

            Direction direction = robot.getCurrentDirection();
            switch (direction) {
                case NORTH:
                    robot.setDirection(Direction.WEST);
                    break;
                case EAST:
                    robot.setDirection(Direction.NORTH);
                    break;
                case WEST:
                    robot.setDirection(Direction.SOUTH);
                    break;
                case SOUTH:
                    robot.setDirection(Direction.EAST);
                    break;
            }

            data.put("message", "Done");
            return new za.co.wethinkcode.robots.protocol.Response("OK", data, null).toJson();
        } catch (Exception e) {
            return "Error creating response: " + e.getMessage();
        }
    }
}
