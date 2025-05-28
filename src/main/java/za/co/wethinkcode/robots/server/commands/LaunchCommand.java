package za.co.wethinkcode.robots.server.commands;

import za.co.wethinkcode.robots.server.world.World;
import za.co.wethinkcode.robots.server.basic.Position;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.robots.RobotType;

import java.util.HashMap;
import java.util.Map;

public class LaunchCommand implements Command {
    private final String robotName;
    private final String robotTypeStr;

    public LaunchCommand(String robotName) {
        this.robotName = robotName;
        this.robotTypeStr = "SCOUT"; // Default type
    }

    public LaunchCommand(String robotName, String robotType) {
        this.robotName = robotName;
        this.robotTypeStr = robotType != null ? robotType : "SCOUT";
    }

    @Override
    public String execute(World world, Robot robot) {
        try {
            // Check if robot is already launched
            if (robot != null) {
                Map<String, Object> data = new HashMap<>();
                data.put("message", "Robot already launched");
                return za.co.wethinkcode.robots.protocol.Response.createErrorResponse("Robot already launched").toJson();
            }

            if (robotName == null || robotName.isBlank()) {
                return za.co.wethinkcode.robots.protocol.Response.createErrorResponse("Missing robot name").toJson();
            }

            // Parse robot type
            RobotType robotType = RobotType.fromString(robotTypeStr);
            if (robotType == null) {
                Map<String, Object> data = new HashMap<>();
                data.put("message", "Invalid robot type. Available types: SNIPER, TANK, SCOUT");
                return za.co.wethinkcode.robots.protocol.Response.createErrorResponse("Invalid robot type").toJson();
            }

            // Find a random valid position for the robot
            Position validPosition = findRandomValidPosition(world);
            if (validPosition == null) {
                Map<String, Object> data = new HashMap<>();
                data.put("message", "No valid position available for robot placement");
                return za.co.wethinkcode.robots.protocol.Response.createErrorResponse("No space available").toJson();
            }

            // Create robot with specified type
            Robot newRobot = new Robot(robotName, robotType, validPosition.getX(), validPosition.getY());

            boolean success = world.addRobot(newRobot);

            if (!success) {
                Map<String, Object> data = new HashMap<>();
                data.put("message", "Launch failed: position already occupied or robot name already exists");
                return za.co.wethinkcode.robots.protocol.Response.createErrorResponse("Launch failed").toJson();
            }

            // Build response data with robot-specific capabilities
            Map<String, Object> data = new HashMap<>();
            data.put("message", "Ready");
            data.put("type", robotType.getDisplayName());
            data.put("position", new int[]{newRobot.getPosition().getX(), newRobot.getPosition().getY()});
            data.put("visibility", newRobot.getVisibility());
            data.put("reload", world.getReloadTime());
            data.put("repair", world.getRepairTime());
            data.put("shields", newRobot.getMaxShieldStrength());
            data.put("shots", newRobot.getMaxShots());
            data.put("shotDistance", newRobot.getShotDistance());

            return za.co.wethinkcode.robots.protocol.Response.createSuccessResponse(data, newRobot).toJson();
        } catch (Exception e) {
            try {
                return za.co.wethinkcode.robots.protocol.Response.createErrorResponse(
                        "Error launching robot: " + e.getMessage()).toJson();
            } catch (Exception ex) {
                return "{\"result\":\"ERROR\",\"data\":{\"message\":\"Internal server error\"}}";
            }
        }
    }

    /**
     * Finds a random valid position for robot placement
     */
    private Position findRandomValidPosition(World world) {
        java.util.Random random = new java.util.Random();
        int maxAttempts = 100; // Prevent infinite loops

        for (int attempt = 0; attempt < maxAttempts; attempt++) {
            // Generate random coordinates within world bounds
            int x = random.nextInt(world.getWidth()) - (world.getWidth() / 2);
            int y = random.nextInt(world.getHeight()) - (world.getHeight() / 2);

            if (world.isValidPosition(x, y)) {
                return new Position(x, y);
            }
        }

        return null; // No valid position found after max attempts
    }
}
