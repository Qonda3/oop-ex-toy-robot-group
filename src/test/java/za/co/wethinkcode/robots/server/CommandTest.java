package za.co.wethinkcode.robots.server;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import za.co.wethinkcode.robots.protocol.Request;
import java.util.Arrays;

/**
 * TDD Story Chapter 4: "The Command Center"
 *
 * With robots and world in place, we needed a command system.
 * These tests drove the implementation of various command classes.
 */
class CommandTest {

    private World world;
    private Robot robot;

    @BeforeEach
    void setUp() {
        world = new World(20, 20);
        robot = new Robot("TestBot", RobotType.SCOUT, 0, 0);
        world.addRobot(robot);
    }

