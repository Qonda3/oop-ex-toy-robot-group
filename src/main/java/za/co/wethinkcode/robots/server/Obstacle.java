package za.co.wethinkcode.robots.server;

<<<<<<<< HEAD:src/main/java/za/co/wethinkcode/robots/server/Obstacle.java
public class Obstacle {
========
/**
 * The Obstacles class represents an obstacle in the robot simulation world.
 * Each obstacle has a position (x, y) and a fixed size.
 */
public class Obstacles {
>>>>>>>> Jemima:src/main/java/za/co/wethinkcode/robots/server/Obstacles.java
    private final int x;
    private final int y;
    private final int size;

<<<<<<<< HEAD:src/main/java/za/co/wethinkcode/robots/server/Obstacle.java
    public Obstacle(int x, int y, int size){

        this.x =x;
        this.y =y;
========
    /**
     * Constructs a new Obstacle with the given position and size.
     *
     * @param x the x-coordinate of the obstacle.
     * @param y the y-coordinate of the obstacle.
     * @param size the size (e.g. width or radius) of the obstacle.
     */
    public Obstacles(int x, int y, int size) {
        this.x = x;
        this.y = y;
>>>>>>>> Jemima:src/main/java/za/co/wethinkcode/robots/server/Obstacles.java
        this.size = size;
    }

    /**
     * Returns the x-coordinate of the obstacle.
     *
     * @return the x value.
     */
    public int getX() {
        return x;
    }
<<<<<<<< HEAD:src/main/java/za/co/wethinkcode/robots/server/Obstacle.java
    public int getY(){
        return y;
    }
    public int getSize(){
========

    /**
     * Returns the y-coordinate of the obstacle.
     *
     * @return the y value.
     */
    public int getY() {
        return y;
    }

    /**
     * Returns the size of the obstacle.
     *
     * @return the size value.
     */
    public int getSize() {
>>>>>>>> Jemima:src/main/java/za/co/wethinkcode/robots/server/Obstacles.java
        return size;
    }

    /**
     * Returns a string representation of the obstacle.
     *
     * @return a string showing the obstacle's position.
     */
    @Override
    public String toString() {
        return "Obstacles{" + "position=" + x + ":" + y + "}";
    }
}
