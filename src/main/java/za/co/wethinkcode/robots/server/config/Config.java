package za.co.wethinkcode.robots.server.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import za.co.wethinkcode.robots.server.world.ObstacleType;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Configuration manager for the robot world simulation.
 * Loads configuration from world.json file in resources.
 */
public class Config {
    private static final String CONFIG_FILE = "world.json";
    private static JsonNode config;
    private static Config instance;
    private final ObjectMapper objectMapper;

    private Config() {
        this.objectMapper = new ObjectMapper();
        loadConfiguration();
    }

    public static Config getInstance() {
        if (instance == null) {
            instance = new Config();
        }
        return instance;
    }

    private void loadConfiguration() {
        try (InputStream input = getClass().getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                System.err.println("Unable to find " + CONFIG_FILE + ", using default values");
                setDefaultConfiguration();
                return;
            }
            config = objectMapper.readTree(input);
            System.out.println("Configuration loaded from " + CONFIG_FILE);
        } catch (IOException e) {
            System.err.println("Error loading configuration: " + e.getMessage());
            setDefaultConfiguration();
        }
    }

    private void setDefaultConfiguration() {
        try {
            String defaultConfig = """
                {
                  "world": {
                    "width": 20,
                    "height": 20
                  },
                  "robot": {
                    "visibility": 10,
                    "reloadTime": 5,
                    "repairTime": 3,
                    "maxShieldStrength": 5,
                    "maxShots": 5
                  },
                  "obstacles": []
                }
                """;
            config = objectMapper.readTree(defaultConfig);
        } catch (IOException e) {
            System.err.println("Error creating default configuration: " + e.getMessage());
        }
    }

    // World Configuration
    public int getWorldWidth() {
        return config.path("world").path("width").asInt(20);
    }

    public int getWorldHeight() {
        return config.path("world").path("height").asInt(20);
    }

    // Robot Configuration
    public int getRobotVisibility() {
        return config.path("robot").path("visibility").asInt(10);
    }

    public int getReloadTime() {
        return config.path("robot").path("reloadTime").asInt(5);
    }

    public int getRepairTime() {
        return config.path("robot").path("repairTime").asInt(3);
    }

    public int getMaxShieldStrength() {
        return config.path("robot").path("maxShieldStrength").asInt(5);
    }

    public int getMaxShots() {
        return config.path("robot").path("maxShots").asInt(5);
    }

    // Obstacle Configuration
    public List<ObstacleConfig> getObstacles() {
        List<ObstacleConfig> obstacles = new ArrayList<>();
        JsonNode obstaclesNode = config.path("obstacles");
        
        if (obstaclesNode.isArray()) {
            for (JsonNode obstacleNode : obstaclesNode) {
                try {
                    String typeStr = obstacleNode.path("type").asText();
                    ObstacleType type = ObstacleType.valueOf(typeStr);
                    
                    JsonNode topLeft = obstacleNode.path("topLeft");
                    JsonNode bottomRight = obstacleNode.path("bottomRight");
                    
                    int topLeftX = topLeft.path("x").asInt();
                    int topLeftY = topLeft.path("y").asInt();
                    int bottomRightX = bottomRight.path("x").asInt();
                    int bottomRightY = bottomRight.path("y").asInt();
                    
                    obstacles.add(new ObstacleConfig(type, topLeftX, topLeftY, bottomRightX, bottomRightY));
                } catch (IllegalArgumentException e) {
                    System.err.println("Invalid obstacle type in configuration: " + e.getMessage());
                }
            }
        }
        
        return obstacles;
    }

    /**
     * Configuration data class for obstacles
     */
    public static class ObstacleConfig {
        public final ObstacleType type;
        public final int topLeftX;
        public final int topLeftY;
        public final int bottomRightX;
        public final int bottomRightY;

        public ObstacleConfig(ObstacleType type, int topLeftX, int topLeftY, int bottomRightX, int bottomRightY) {
            this.type = type;
            this.topLeftX = topLeftX;
            this.topLeftY = topLeftY;
            this.bottomRightX = bottomRightX;
            this.bottomRightY = bottomRightY;
        }

        @Override
        public String toString() {
            return String.format("%s obstacle from (%d,%d) to (%d,%d)", 
                type, topLeftX, topLeftY, bottomRightX, bottomRightY);
        }
    }

    /**
     * Get the raw configuration as JsonNode for advanced usage
     */
    public JsonNode getRawConfig() {
        return config;
    }

    /**
     * Get a specific configuration value by path
     */
    public JsonNode getConfigValue(String... path) {
        JsonNode current = config;
        for (String segment : path) {
            current = current.path(segment);
        }
        return current;
    }

    /**
     * Utility method to reload configuration
     */
    public void reload() {
        loadConfiguration();
    }

    /**
     * Save current configuration to a JSON string (for debugging/export)
     */
    public String toJsonString() {
        try {
            return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(config);
        } catch (IOException e) {
            return "Error serializing configuration: " + e.getMessage();
        }
    }

    /**
     * Validate configuration values
     */
    public boolean isValid() {
        try {
            // Check required fields
            if (getWorldWidth() <= 0 || getWorldHeight() <= 0) {
                System.err.println("Invalid world dimensions");
                return false;
            }
            
            if (getRobotVisibility() <= 0) {
                System.err.println("Invalid robot visibility");
                return false;
            }
            
            if (getReloadTime() <= 0 || getRepairTime() <= 0) {
                System.err.println("Invalid timing configuration");
                return false;
            }
            
            if (getMaxShieldStrength() <= 0 || getMaxShots() <= 0) {
                System.err.println("Invalid robot capabilities");
                return false;
            }
            
            // Validate obstacles
            for (ObstacleConfig obstacle : getObstacles()) {
                if (obstacle.topLeftX >= obstacle.bottomRightX || 
                    obstacle.topLeftY <= obstacle.bottomRightY) {
                    System.err.println("Invalid obstacle dimensions: " + obstacle);
                    return false;
                }
            }
            
            return true;
        } catch (Exception e) {
            System.err.println("Configuration validation error: " + e.getMessage());
            return false;
        }
    }
}
