package World;

public class Obstacle {

    private final String type = "MOUNTAIN";
    private final int topLeftX = 10;
    private final int topLeftY = 10;
    private final int width = 5;
    private final int height = 5;

    // Check if given coordinates collide with this obstacle
    public boolean blocksPosition(int x, int y) {
        return x >= topLeftX &&
                x < topLeftX + width && //Check if the coordinates collide with this obstacle
                y >= topLeftY &&
                y < topLeftY + height;
    }


    public String getType() {
        return type; // gets the type of obstacle which is the "mountain"
    }

    // Simple string representation
    @Override
    public String toString() {
        return String.format("%s at (%d,%d) size %dx%d",
                type, topLeftX, topLeftY, width, height);
    }
}