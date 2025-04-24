package za.co.wethinkcode.robots.server;

import java.util.ArrayList;
import java.util.List;

public class World {
    private final int width;
    private final int height;
    private final List<Obstacle> obstacles;

    public static final int DEFAULT_WIDTH = 20;
    public static int DEFAULT_HEIGHT = 20;

    public World(){ this(DEFAULT_WIDTH, DEFAULT_HEIGHT); }

    public World(int width, int height) {
        this.width = width;
        this.height = height;
        this.obstacles = new ArrayList<>();

        // Add a hard-coded obstacle
        addObstacle(new Obstacle(5, 5, 1));
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void addObstacle(Obstacle obstacle) {
        obstacles.add(obstacle);
    }

    public List<Obstacle> getObstacles() {
        return obstacles;
    }

    public String dump() {
        StringBuilder result = new StringBuilder();
        result.append("World: ").append(width).append("x").append(height).append("\n");
        return result.toString();
    }

}
