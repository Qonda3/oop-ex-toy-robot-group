package za.co.wethinkcode.robots.server.robots;

import za.co.wethinkcode.robots.server.world.World;
import za.co.wethinkcode.robots.server.commands.Command;

/**
 * Server command to display available robot types and their capabilities.
 */
public class RobotTypesCommand implements Command {

    @Override
    public String execute(World world, Robot robot) {
        StringBuilder result = new StringBuilder("Available Robot Types:\n");
        
        for (RobotType type : RobotType.values()) {
            result.append("  ").append(type).append("\n");
        }
        
        result.append("\nUsage: launch <robot_name> <robot_type>\n");
        result.append("Example: launch MySniper SNIPER");
        
        return result.toString();
    }
}
