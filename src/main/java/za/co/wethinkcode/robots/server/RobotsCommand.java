package za.co.wethinkcode.robots.server;
<<<<<<< HEAD
import java.util.List;
public class RobotsCommand implements Command {
    @Override
    public String execute(World world, Robot robot) {
        List<String> robotNames = world.getRobotNames();

        StringBuilder result = new StringBuilder("Robots in the world:\n");
        if (robotNames.isEmpty()) {
            result.append("  None");
        } else {
            for (String name : robotNames) {
                result.append("  ").append(name).append("\n");
            }
        }

=======

import java.util.List;

public class RobotsCommand implements Command {

    @Override
    public String execute(World world, Robot robot) {
        // Get the names of all robots in the world
        List<String> robotNames = world.getRobotNames();

        // Start building the output
        StringBuilder result = new StringBuilder("Robots in the world:\n");

        // Check if there are any robots
        if (robotNames.isEmpty()) {
            result.append("  None");
        } else {
            // Go through each robot and print its details
            for (String name : robotNames) {
                Robot r = world.getRobot(name);
                if (r != null) {
                    Position pos = r.getPosition();
                    Direction dir = r.getCurrentDirection();
                    boolean isActive = r.isActive();

                    // Show name, position, direction, and status
                    result.append(String.format("  %s - Position: (%d,%d), Direction: %s, Status: %s\n",
                            name, pos.getX(), pos.getY(), dir, isActive ? "Active" : "Shutdown"));
                } else {
                    // In case the robot can't be found
                    result.append("  ").append(name).append(" - Robot not found\n");
                }
            }
        }

        // Return the final output
>>>>>>> 4a94137ef9a6becd507e3cc7f25007ebf8851412
        return result.toString();
    }
}
