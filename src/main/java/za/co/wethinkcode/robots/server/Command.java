package za.co.wethinkcode.robots.server;

/**
 * The Command interface defines a contract for all commands
 * that can be executed by a robot in the world.
 * Implementing classes must define how the command interacts with
 * the robot and the world environment.
 */
public interface Command {

    /**
     * Executes the command using the provided world and robot context.
     *
     * @param world the World object representing the environment the robot operates in.
     * @param robot the Robot object executing the command.
     * @return a String result, typically a response or outcome message.
     */
    String execute(World world, Robot robot);
}
