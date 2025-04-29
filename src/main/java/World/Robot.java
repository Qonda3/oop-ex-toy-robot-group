package World;

public class Robot {
    private final Position TOP_LEFT = new Position(-100, 200);
    private final Position BOTTOM_RIGHT = new Position(100, -200);
    public static final Position CENTRE = new Position(0, 0);
    private String status;
    private final String name;
    public static boolean blocked;
    private Position position;
    private Direction currentDirection;

    public Robot(String name) {
        this.name = name;
        currentDirection = Direction.NORTH;
        position = CENTRE;
        status = "Ready";
        blocked = true;


    }



}
