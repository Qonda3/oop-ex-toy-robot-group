package za.co.wethinkcode.robots.server;

public class DumpCommand extends Command {
    @Override
    public boolean execute(Robot target) {
        target.showObstacles();

        System.out.println("=== Robot Dump ===");
        List<Robot> allRobots = Robot.getRobot();


        for (Robot robot : allRobots) {
            System.out.println("Name; " + robots.getName());
            System.out.println("State; " + robots.getState());
            System.out.println("____________");
        }

        return true;
    }
}