package za.co.wethinkcode.robots.server;

/**
 * Represents a command to turn the robot 90 degrees to the right (clockwise).
 */
public class RightCommand {

    /**
     * Executes the right turn command on the given robot.
     * Updates the robot's direction by rotating it 90 degrees to the right,
     * and sets the robot's status message accordingly.
     *
     * @param target the robot to apply the command to
     * @return true indicating the command was successfully executed
     */
    public static boolean execute(Robot target) {
        Direction direction = target.getCurrentDirection();
        switch (direction) {
            case NORTH:
                target.setDirection(Direction.EAST);
                break;
            case EAST:
                target.setDirection(Direction.SOUTH);
                break;
            case WEST:
                target.setDirection(Direction.NORTH);
                break;
            case SOUTH:
                target.setDirection(Direction.WEST);
                break;
        }
        target.setStatus("Robot turned right.");
        return true;
    }
}

