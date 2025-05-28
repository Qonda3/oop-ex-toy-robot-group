package za.co.wethinkcode.robots.server;

/**
 * Represents a command to turn the robot 90 degrees to the left (counter-clockwise).
 */
public abstract class LeftCommand implements Command {

    /**
     * Executes the left turn command on the given robot.
     * Updates the robot's direction by rotating it 90 degrees to the left,
     * and sets the robot's status message accordingly.
     *
     * @param target the robot to apply the command to
     * @return true indicating the command was successfully executed
     */
    public static boolean execute(Robot target) {
        Direction direction = target.getCurrentDirection();
        switch (direction) {
            case NORTH:
                target.setDirection(Direction.WEST);
                break;
            case EAST:
                target.setDirection(Direction.NORTH);
                break;
            case WEST:
                target.setDirection(Direction.SOUTH);
                break;
            case SOUTH:
                target.setDirection(Direction.EAST);
                break;
        }
        target.setStatus("Robot turned left.");
        return true;
    }
}

