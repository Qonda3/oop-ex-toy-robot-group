package za.co.wethinkcode.robots.server;

public class RightCommand{

    public static boolean execute(Robot target) {
        Direction direction = target.getCurrentDirection();
        switch (direction) {
            case NORTH :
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
