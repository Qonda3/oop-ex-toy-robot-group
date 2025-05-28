package za.co.wethinkcode.robots.server;

public class DumpCommand implements Command {
    @Override
    public String execute(World world, Robot robot) {
        return world.dump();
    }
}

