package za.co.wethinkcode.robots.server.commands;

import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.world.World;
/**
 * Shows the current state of the world including all robots and obstacles.
 */
public class DumpCommand implements Command {
    /**
     * Returns a dump of the entire world state.
     */
    @Override
    public String execute(World world, Robot robot) {
        return world.dump();
    }
}
