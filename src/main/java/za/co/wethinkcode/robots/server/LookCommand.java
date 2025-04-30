package za.co.wethinkcode.robots.server;

import java.util.List;
//this command allows a robot to see what objects are visible in its line of sight.
//The LookCommand queries the world for objects visible to the robot and formats them into a human-readable response.
public class LookCommand implements Command {
    @Override
    public String execute(World world, Robot robot) {
        // Call the world's look method to get objects visible to the robot
        List<String> visibleObjects = world.look(robot);

        // Start building the response message
        StringBuilder result = new StringBuilder("I can see:\n");

        // Check if there are any visible objects
        if (visibleObjects.isEmpty()) {
            // If nothing is visible, add "Nothing" to the response
            result.append("  Nothing");
        } else {
            // If objects are visible, add each one to the response with proper formatting
            for (String object : visibleObjects) {
                result.append("  ").append(object).append("\n");
            }
        }

        // Return the complete response string
        return result.toString();
    }
}
