package za.co.wethinkcode.robots.server;

public class StateCommand implements Command {
    @Override
    public String execute(World world, Robot robot) {
        return "State: " +
                "\n  Position: (" + robot.getX() + "," + robot.getY() + ")" +
                "\n  Direction: " + robot.getDirection() +
                "\n  Shield: 5" +  // Default value
                "\n  Shots: 10" +  // Default value
                "\n  Status: NORMAL";  // Default value
    }
}
