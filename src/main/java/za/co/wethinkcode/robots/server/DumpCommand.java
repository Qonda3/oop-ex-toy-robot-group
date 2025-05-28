package za.co.wethinkcode.robots.server;

/**
 * The DumpCommand class implements the Command interface.
 * This command is used to trigger the dumping of the world's internal state.
 * It is typically used for debugging or monitoring purposes.
 */
public class DumpCommand implements Command {

    @Override
    public String execute(World world, Robot robot) {
        return world.dump();
    }
}

