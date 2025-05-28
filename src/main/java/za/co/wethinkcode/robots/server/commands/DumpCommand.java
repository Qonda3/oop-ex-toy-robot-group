package za.co.wethinkcode.robots.server.commands;

import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.world.World;

public class DumpCommand implements Command {
    @Override
    public String execute(World world, Robot robot) {
        return world.dump();
    }
}
