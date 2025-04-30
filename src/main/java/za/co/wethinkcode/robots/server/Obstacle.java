package za.co.wethinkcode.robots.server;


public class Obstacle {

    private final String type = "MOUNTAIN";
    private final int topLeftX = 10;
    private final int topLeftY = 10;
    private final int width = 5;
    private final int height = 5;

    // Check if given coordinates collide with this obstacle
    
    // TODO: error handling
    
    public boolean blocksPosition(int x, int y) {
        return x >= topLeftX &&
                x < topLeftX + width && //Checks if coordinates are inside the obstacle
                y >= topLeftY &&
                y < topLeftY + height;
    }


    public String getType() {
        return type; // Returns "MOUNTAIN"

    }
}