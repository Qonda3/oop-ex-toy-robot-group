package za.co.wethinkcode.robots.server;

import java.util.List;

public class LookCommand implements Command {
    @Override
    public String execute(World world, Robot robot) {
        List<String> visibleObjects = world.look(robot);
        StringBuilder result = new StringBuilder("I can see:\n");

        if (visibleObjects.isEmpty()) {
            result.append("  Nothing");
        } else {
            for (String object : visibleObjects) {
                result.append("  ").append(object).append("\n");
            }
        }

        return result.toString();
    }
}