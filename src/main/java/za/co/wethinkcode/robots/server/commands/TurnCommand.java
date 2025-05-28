package za.co.wethinkcode.robots.server.commands;

import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.world.World;
import za.co.wethinkcode.robots.server.basic.Direction;

import java.util.HashMap;
import java.util.Map;

/**
 * Implements the turn command for changing a robot's direction.
 */
public class TurnCommand implements Command {
    private final String turnDirection;

    /**
     * Creates a new turn command with the specified direction.
     *
     * @param turnDirection The direction to turn ("left" or "right")
     */
    public TurnCommand(String turnDirection) {
        this.turnDirection = turnDirection;
    }

    /**
     * Executes the turn command and returns the result.
     *
     * @param world The world containing all objects
     * @param robot The robot to turn
     * @return A message indicating the result of the turn
     */
    @Override
    public String execute(World world, Robot robot) {
        // Update robot timers first
        world.updateRobotTimers();

        // Check if robot is destroyed
        if (robot.isDestroyed()) {
            Map<String, Object> data = new HashMap<>();
            data.put("message", "Robot is destroyed and cannot turn");
            try {
                return new za.co.wethinkcode.robots.protocol.Response("ERROR", data, null).toJson();
            } catch (Exception e) {
                return "Error: Robot is destroyed";
            }
        }

        // Check if robot is reloading or repairing
        if (robot.isReloading()) {
            Map<String, Object> data = new HashMap<>();
            data.put("message", "Cannot turn while reloading");
            try {
                return new za.co.wethinkcode.robots.protocol.Response("ERROR", data, null).toJson();
            } catch (Exception e) {
                return "Error: Cannot turn while reloading";
            }
        }

        if (robot.isRepairing()) {
            Map<String, Object> data = new HashMap<>();
            data.put("message", "Cannot turn while repairing");
            try {
                return new za.co.wethinkcode.robots.protocol.Response("ERROR", data, null).toJson();
            } catch (Exception e) {
                return "Error: Cannot turn while repairing";
            }
        }

        Direction currentDirection = robot.getCurrentDirection();
        Direction newDirection;

        // Determine the new direction based on the current direction and turn direction
        if (turnDirection.equals("left")) {
            switch (currentDirection) {
                case NORTH:
                    newDirection = Direction.WEST;
                    break;
                case EAST:
                    newDirection = Direction.NORTH;
                    break;
                case SOUTH:
                    newDirection = Direction.EAST;
                    break;
                case WEST:
                    newDirection = Direction.SOUTH;
                    break;
                default:
                    newDirection = currentDirection;
            }
        } else { // right
            switch (currentDirection) {
                case NORTH:
                    newDirection = Direction.EAST;
                    break;
                case EAST:
                    newDirection = Direction.SOUTH;
                    break;
                case SOUTH:
                    newDirection = Direction.WEST;
                    break;
                case WEST:
                    newDirection = Direction.NORTH;
                    break;
                default:
                    newDirection = currentDirection;
            }
        }

        // Update the robot's direction
        robot.setDirection(newDirection);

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
