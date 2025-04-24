package za.co.wethinkcode.robots.server;

public class Obstacle {
    private final int x;
    private final int y;
    private final int size;

    public Obstacle(int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.size = size;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getSize() {
        return size;
    }

    @Override
    public String toString() {
        return "Obstacle{" +
                "position=(" + x + "," + y + ")" +
                ", size=" + size +
                '}';
    }
}
