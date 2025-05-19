package za.co.wethinkcode.robots.server;

public class FireCommand  implements Command {
    @Override
    public String execute(World world, Robot robot) {
        if (robot.getShots() <= 0) {
            return "Cannot fire - no shots left.";
        }

        Position position = robot.getPosition();
        Direction direction = robot.getCurrentDirection();

        robot.fire();

        StringBuilder result = new StringBuilder();
        result.append("Fired in direction ").append(direction);
        result.append("\nShots left: ").append(robot.getShots());

        return result.toString();
    }
}
