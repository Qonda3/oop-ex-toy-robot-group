package za.co.wethinkcode.robots.integration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import za.co.wethinkcode.robots.server.*;
import za.co.wethinkcode.robots.protocol.*;
import java.util.Arrays;

/**
 * TDD Story Epilogue: "The Grand Battle"
 *
 * Finally, we needed integration tests to ensure all components work together.
 * These tests tell the story of epic robot battles in our completed world.
 */
class IntegrationTest {

    private World world;

    @BeforeEach
    void setUp() {
        world = new World(20, 20);
    }
}