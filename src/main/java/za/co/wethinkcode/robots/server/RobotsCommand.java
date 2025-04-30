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
                    result.append("  ").append(name).append("\n");
                }
            }

            return result.toString();
        }

    }
