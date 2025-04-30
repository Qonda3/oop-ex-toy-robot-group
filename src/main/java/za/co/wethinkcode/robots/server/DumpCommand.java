package za.co.wethinkcode.robots.server;

/**
 * The DumpCommand class implements the Command interface.
 * This command is used to trigger the dumping of the world's internal state.
 * It is typically used for debugging or monitoring purposes.
 */
public class DumpCommand implements Command {

    /**
     * Executes the dump command.
     *
     * @param world the World object representing the environment in which the robot operates.
     * @param robot the Robot that issued the command (not used in this command).
     * @return a String representing the dumped state of the world.
     */
    @Override
    public String execute(World world, Robot robot) {
        return world.dump();
    }
}