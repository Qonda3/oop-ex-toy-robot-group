package World;

public class Obstacle {
    // Hard-coded properties
    private final String type = "MOUNTAIN";
    private final int x = 10, y = 10;
    private final int width = 5, height = 5;

    // Core functionality (essential)
    public boolean isAt(int checkX, int checkY) {
        return checkX >= x && checkX < x + width &&
                checkY >= y && checkY < y + height;
    }


    public String getInfo() {  //needed when you want to print the obstacle
        return type + " at (" + x + "," + y + ") size " + width + "x" + height;
    }
}