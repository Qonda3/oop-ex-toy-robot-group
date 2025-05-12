package za.co.wethinkcode.robots.server;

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
                Robot r = world.getRobot(name);
                if (r != null) {
                    Position pos = r.getPosition();
                    Direction dir = r.getCurrentDirection();
                    boolean isActive = r.isActive();
                    result.append(String.format("  %s - Position: (%d,%d), Direction: %s, Status: %s\n",
                            name, pos.getX(), pos.getY(), dir, isActive ? "Active" : "Shutdown"));
                } else {
                    result.append("  ").append(name).append(" - Robot not found\n");
                }
            }
        }

        return result.toString();
    }
}
