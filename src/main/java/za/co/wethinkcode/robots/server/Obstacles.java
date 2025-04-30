package za.co.wethinkcode.robots.server;

public class Obstacles {
    private final int x;
    private final int y;
    private final int size;

    public Obstacles(int x, int y, int size){

        this.x =x;
        this.y =y;
        this.size = size;

    }
    public int getX() {
        return x;
    }
    public int GetY(){
        return y;
    }
    public int GetSize(){
        return size;
    }

    @Override
    public String toString(){
        return "Obstacles{" + "position=" + x + ":" + y + "}";
    }
}
