package za.co.wethinkcode.robots.server;

import java.util.List;

/**
 * The RobotsCommand class implements the Command interface.
 * This command retrieves and returns a list of all robot names currently
 * present in the simulation world.
 */
public class RobotsCommand implements Command {

    /**
     * Executes the robots command.
     * It fetches the names of all robots from the world and formats them into a readable string.
     *
     * @param world the World object representing the environment in which the robots exist.
     * @param robot the Robot that issued the command (not directly used in this command).
     * @return a String listing all robot names, or "None" if no robots are present.
     */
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