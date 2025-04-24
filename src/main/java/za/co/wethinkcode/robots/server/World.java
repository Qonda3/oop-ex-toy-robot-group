package za.co.wethinkcode.robots.server;

public class World {
    private final int width;
    private final int height;

    public static final int DEFAULT_WIDTH = 20;
    public static int DEFAULT_HEIGHT = 20;

    public World(){ this(DEFAULT_WIDTH, DEFAULT_HEIGHT); }

    public World(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public String dump() {
        StringBuilder result = new StringBuilder();
        result.append("World: ").append(width).append("x").append(height).append("\n");
        return result.toString();
    }

}
