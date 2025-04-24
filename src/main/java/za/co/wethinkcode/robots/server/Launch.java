package za.co.wethinkcode.robots.server;

public class LaunchCommand implements Command {
    private final String name;

    public LaunchCommand(String name) {
        this.name = name;
    }

    @Override
    public String execute(World world, Robot robot) {
        // If robot is null, this is a new robot being launched
        if (robot == null) {
            Robot newRobot = new Robot(name, 0, 0); // Start at origin
            if (world.addRobot(newRobot)) {
                return "Robot " + name + " launched successfully at position (0,0)";
            } else {
                return "Could not launch robot " + name + ". Name already exists or position is invalid.";
            }
        }

        // If robot already exists, return error
        return "Robot " + name + " already exists.";
    }
}

