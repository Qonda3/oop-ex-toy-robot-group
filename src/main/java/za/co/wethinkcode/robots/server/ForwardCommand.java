package za.co.wethinkcode.robots.server;

/**
 * Represents a command to move the robot forward in the direction
 * it is currently facing, by a specified number of steps.
 */
public class ForwardCommand {

    /**
     * Executes the forward movement command on the given robot.
     * Attempts to move the robot forward by the number of steps specified
     * in the argument. Updates the robot's status message based on the outcome.
     *
     * @param target   the robot to apply the command to
     * @param argument the number of steps to move forward (as a string)
     * @return true indicating the command was successfully executed
     * @throws NumberFormatException if the argument is not a valid integer
     */
    public static boolean execute(Robot target, String argument) {
        int steps = Integer.parseInt(argument);
        if (target.updatePosition(steps)) {
            target.setStatus("Moved forward by " + steps + " steps.");
        } else {
            target.setStatus("Sorry, I cannot go outside my safe zone.");
        }
        return true;
    }
}

