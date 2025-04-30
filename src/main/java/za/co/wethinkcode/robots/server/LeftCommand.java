package za.co.wethinkcode.robots.server;

public class LeftCommand extends Command{
    public static boolean execute(Robot target) {
        Direction direction = target.getCurrentDirection(); // TODO: create a getDirection method in the Robot class
        switch (direction) {
            case NORTH :
                target.setDirection(Direction.WEST); // TODO: create a setDirection method in the Robot class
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
        target.setStatus("Robot turned left."); //TODO: create a setStatus method in the Robot class
        return true;
    }
}

