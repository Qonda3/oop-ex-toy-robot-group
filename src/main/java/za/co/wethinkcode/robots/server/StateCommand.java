package za.co.wethinkcode.robots.server;
/**
 * Implements the "state" command that reports a robot's current status and attributes.
 * Uses default values for features such as (shield, shots, status) which are not yet implemented
 */
public class StateCommand implements Command {
    /**
     *   This method executes the state command and returns a formatted string
     *      containing all the robot's current state information
     */

    @Override
    public String execute(World world, Robot robot) {
        /**
         *     Build and return a string containing the robot's state information
         *     The string is formatted with multiple lines for readability
          */

        return "State: " +
                // Position shows the robot's current X,Y coordinates in the world
                "\n  Position: (" + robot.getPosition().getX() + "," + robot.getPosition().getY() + ")" +

                // Direction shows which way the robot is facing (NORTH, EAST, SOUTH, WEST)
                "\n  Direction: " + robot.getCurrentDirection().toString() +

                // This will be implemented in iteration 3
                "\n  Shield: 5" +  // Default value

                // This represents how many shots the robot has remaining
                "\n  Shots: " + robot.getShots() + "/" +  // Default value

                // Status - currently using a default value of NORMAL
                "\n  Status: NORMAL";  // Default value
    }
}
