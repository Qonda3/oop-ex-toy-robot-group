package World;

public class Robot {
    private final Position TOP_LEFT = new Position(-100, 200);
    private final Position BOTTOM_RIGHT = new Position(100, -200);
    private String status;
    private final String name;
    //public static boolean blocked;
    private Position position;
    private Direction currentDirection;

    public Robot(String name) {
        this.name = name;
        currentDirection = Direction.NORTH;
        status = "Ready";
        //blocked = true;
        position = new Position(0,0);


    }

    public String getName(){
        return this.name;
    }
    public void getStatus(){
        System.out.println(status);
    }

    public void setStatus(String newStatus){
        this.status = newStatus;
    }
    public Position getPosition(){
        return this.position;
    }
    public Direction getCurrentDirection(){
        return this.currentDirection;
    }



}
