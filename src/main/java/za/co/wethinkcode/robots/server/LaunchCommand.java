package za.co.wethinkcode.robots.server;

/**
 * this class Implements the launch command for creating new robots in the simulation.
 * It's responsible for creating and adding new robots to the world with unique names
 */
public class LaunchCommand implements Command {
    private final String name;

    /**
     * Creates a new launch command for a robot with the specified name.
     * @param name The name for the new robot
     */
    public LaunchCommand(String name) {
        this.name = name;
    }

    /**
     * Executes the launch command to create a new robot in the world.
     * It returns a string message indicating success or failure
     */
    @Override
    public String execute(World world, Robot robot) {
        // If robot is null,it means a new robot is being launched
        if (robot == null) {

            // Create a new robot with the specified name at the origin (0,0)
            Robot newRobot = new Robot(name); // Start at origin
            // Attempt to add the robot to the world

            // The world.addRobot method handles checking for name uniqueness
            if (world.addRobot(newRobot)) {
                // Robot was successfully added to the world
                return "Robot " + name + " launched successfully at position (0,0)" +
                        "\nShots: " + newRobot.getShots();
            } else {
                // Robot could not be added - either name already exists
                // or the position (0,0) is invalid (occupied by obstacle or another robot)
                return "Could not launch robot " + name + ". Name already exists or position is invalid.";
            }
        }
        // If robot is not null, it means a robot with this name already exists
        return "Robot " + name + " already exists.";
    }
}