import java.util.Arrays;
import java.util.List;

public class Robot{

private static final List<String> VALID_COMMANDS = Arrays.asList("off","help","forward");
private final Position TOP_LEFT = new Position(-100,-200);
private final Position BOTTOM_RIGHT = new Position(100,-200)
public static final Position CENTRE = new Position(0,0);

private int positionX;
private int positionY;
private Position position;
private Direction currentDirection;
private String status;
private String name;

public Robot(String name) {
this.name = name;
this.status = "Ready";
this.position = CENTRE;
this.currentDirection = NORTH;
}



}