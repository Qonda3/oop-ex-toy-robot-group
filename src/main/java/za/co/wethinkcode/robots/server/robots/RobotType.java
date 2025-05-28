package za.co.wethinkcode.robots.server.robots;

/**
 * Enum representing different types of robots with their specific capabilities.
 */
public enum RobotType {
    SNIPER("Sniper", 5, 1, 3, 8),    // Long range, few shots, low shield, high visibility
    TANK("Tank", 2, 5, 8, 5),       // Short range, many shots, high shield, low visibility
    SCOUT("Scout", 3, 3, 5, 12);    // Balanced stats, high visibility

    private final String displayName;
    private final int shotDistance;
    private final int maxShots;
    private final int maxShield;
    private final int visibility;

    RobotType(String displayName, int shotDistance, int maxShots, int maxShield, int visibility) {
        this.displayName = displayName;
        this.shotDistance = shotDistance;
        this.maxShots = maxShots;
        this.maxShield = maxShield;
        this.visibility = visibility;
    }

    public String getDisplayName() { return displayName; }
    public int getShotDistance() { return shotDistance; }
    public int getMaxShots() { return maxShots; }
    public int getMaxShield() { return maxShield; }
    public int getVisibility() { return visibility; }

    /**
     * Parse robot type from string, case-insensitive
     */
    public static RobotType fromString(String type) {
        if (type == null) return null;
        
        for (RobotType robotType : values()) {
            if (robotType.name().equalsIgnoreCase(type) || 
                robotType.displayName.equalsIgnoreCase(type)) {
                return robotType;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return displayName + " (Range:" + shotDistance + ", Shots:" + maxShots + 
               ", Shield:" + maxShield + ", Vision:" + visibility + ")";
    }
}
