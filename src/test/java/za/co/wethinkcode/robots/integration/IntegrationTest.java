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

    @Test
    @DisplayName("Epic: The Three Warriors Unite - Complete robot lifecycle")
    void testCompleteRobotLifecycle() throws Exception {
        // Chapter 1: The Arrival
        // Given: Three different robot types are launched
        LaunchCommand sniperLaunch = new LaunchCommand("Hawkeye", "SNIPER");
        LaunchCommand tankLaunch = new LaunchCommand("Bulldozer", "TANK");
        LaunchCommand scoutLaunch = new LaunchCommand("Explorer", "SCOUT");

        String sniperResult = sniperLaunch.execute(world, null);
        String tankResult = tankLaunch.execute(world, null);
        String scoutResult = scoutLaunch.execute(world, null);

        // Then: All robots should be successfully launched
        assertTrue(sniperResult.contains("\"result\":\"OK\""));
        assertTrue(tankResult.contains("\"result\":\"OK\""));
        assertTrue(scoutResult.contains("\"result\":\"OK\""));
        assertEquals(3, world.getRobotNames().size());

        // Chapter 2: The Reconnaissance
        Robot scout = world.getRobot("Explorer");
        LookCommand lookCommand = new LookCommand();
        String lookResult = lookCommand.execute(world, scout);

        // Then: Scout should see other robots with its superior vision
        assertTrue(lookResult.contains("\"result\":\"OK\""));

        // Chapter 3: The Positioning
        Robot sniper = world.getRobot("Hawkeye");
        int initialY = sniper.getPosition().getY();
        ForwardCommand moveCommand = new ForwardCommand(2);
        String moveResult = moveCommand.execute(world, sniper);

        // Then: Sniper should move to a new position
        assertTrue(moveResult.contains("\"result\":\"OK\""));
        assertEquals(initialY + 2, sniper.getPosition().getY());

        // Chapter 4: The Battle
        FireCommand fireCommand = new FireCommand();
        String fireResult = fireCommand.execute(world, sniper);

        // Then: Sniper should fire successfully
        assertTrue(fireResult.contains("\"result\":\"OK\""));
        assertEquals(0, sniper.getShots()); // Sniper only has 1 shot

        // Chapter 5: The Reload
        ReloadCommand reloadCommand = new ReloadCommand();
        String reloadResult = reloadCommand.execute(world, sniper);

        // Then: Sniper should start reloading
        assertTrue(reloadResult.contains("\"result\":\"OK\""));
        assertTrue(sniper.isReloading());
    }

    @Test
    @DisplayName("Epic: The Duel of Titans - Robot vs Robot combat")
    void testRobotVsRobotCombat() throws Exception {
        // Given: Two robots positioned for combat
        Robot sniper = new Robot("Attacker", RobotType.SNIPER, 0, 0);
        Robot tank = new Robot("Defender", RobotType.TANK, 0, 3); // 3 steps north

        world.addRobot(sniper);
        world.addRobot(tank);

        int initialTankShield = tank.getShieldStrength();

        // When: Sniper fires at tank (DON'T call fire() first - let fireShot handle it)
        String result = world.fireShot(sniper);

        // Then: Fire shot should hit the tank (they're aligned and within range)
        assertTrue(result.contains("Hit robot Defender"));
        assertEquals(initialTankShield - 1, tank.getShieldStrength());
        assertEquals(0, sniper.getShots()); // Sniper used its only shot
    }

    @Test
    @DisplayName("Epic: The Obstacle Course - Navigation challenge")
    void testObstacleNavigation() throws Exception {
        // Given: A robot positioned to encounter the mountain obstacle
        Robot scout = new Robot("Navigator", RobotType.SCOUT, -6, 4);
        world.addRobot(scout);

        // When: Scout tries to move east toward the mountain (at -5,5 to -3,3)
        scout.setDirection(Direction.EAST);
        ForwardCommand moveCommand = new ForwardCommand(1); // Just 1 step to hit obstacle
        String result = moveCommand.execute(world, scout);

        // Then: Scout should be obstructed by the mountain
        assertTrue(result.contains("\"result\":\"OK\""));
        assertTrue(result.contains("Obstructed"));
        assertEquals(-6, scout.getPosition().getX()); // Should not have moved
    }

    @Test
    @DisplayName("Epic: The Pit of Despair - Bottomless pit encounter")
    void testBottomlessPitEncounter() throws Exception {
        // Given: A robot positioned to fall into the bottomless pit
        Robot victim = new Robot("Unlucky", RobotType.SCOUT, 8, 3);
        world.addRobot(victim);

        // When: Robot moves south into the pit (pit is at 7,2 to 9,0)
        victim.setDirection(Direction.SOUTH);
        ForwardCommand moveCommand = new ForwardCommand(2); // Move 2 steps south to (8,1)
        String result = moveCommand.execute(world, victim);

        // Then: Robot should fall into the pit and be destroyed
        assertTrue(result.contains("\"result\":\"OK\""));
        assertTrue(result.contains("bottomless pit") || victim.isDestroyed());
        assertTrue(victim.isDestroyed());
    }

    @Test
    @DisplayName("Epic: The Command Protocol - Full client-server simulation")
    void testCommandProtocol() throws Exception {
        // Given: A JSON request to launch a tank
        String jsonRequest = "{\"robot\":\"Fortress\",\"command\":\"launch\",\"arguments\":[\"TANK\"]}";
        Request request = Request.fromJson(jsonRequest);

        // When: We parse and execute the command
        Command command = CommandParser.parse(request);
        String result = command.execute(world, null);

        // Then: Tank should be launched and response should be valid JSON
        assertNotNull(command);
        assertTrue(command instanceof LaunchCommand, "Should be LaunchCommand");
        assertTrue(result.contains("\"result\":\"OK\""));

        // And we should be able to parse the response
        Response response = Response.fromJson(result);
        assertEquals("OK", response.getResult());
        assertNotNull(world.getRobot("Fortress"));
        assertEquals(RobotType.TANK, world.getRobot("Fortress").getRobotType());
    }

    @Test
    @DisplayName("Epic: The Vision Test - Different robot vision ranges")
    void testRobotVisionDifferences() throws Exception {
        // Given: Robots with different vision capabilities at separate positions
        Robot sniper = new Robot("Eagle", RobotType.SNIPER, 0, 0);    // Vision: 8
        Robot tank = new Robot("Mole", RobotType.TANK, 1, 0);         // Vision: 5
        Robot scout = new Robot("Hawk", RobotType.SCOUT, 2, 0);       // Vision: 12

        // And a target at distance 6 (within sniper and scout vision, outside tank vision)
        Robot target = new Robot("Target", RobotType.SCOUT, 0, 6);   // 6 steps north of sniper

        world.addRobot(sniper);
        world.addRobot(tank);
        world.addRobot(scout);
        world.addRobot(target);

        // When: Each robot looks around
        var sniperVision = world.look(sniper);
        var tankVision = world.look(tank);
        var scoutVision = world.look(scout);

        // Then: Vision should work according to capabilities
        boolean sniperSeesTarget = sniperVision.stream().anyMatch(s -> s.contains("Target"));
        boolean tankSeesTarget = tankVision.stream().anyMatch(s -> s.contains("Target"));
        boolean scoutSeesTarget = scoutVision.stream().anyMatch(s -> s.contains("Target"));

        assertTrue(sniperSeesTarget, "Sniper should see target at distance 6 (vision 8)");
        assertFalse(tankSeesTarget, "Tank should NOT see target at distance 6 (vision 5)");
        assertTrue(scoutSeesTarget, "Scout should see target at distance 6 (vision 12)");
    }

    @Test
    @DisplayName("Epic: The Repair Shop - Robot maintenance cycle")
    void testRobotMaintenanceCycle() throws Exception {
        // Given: A damaged robot
        Robot tank = new Robot("Wounded", RobotType.TANK, 0, 0);
        world.addRobot(tank);

        // Damage the robot
        tank.takeDamage();
        tank.takeDamage();
        int damagedShield = tank.getShieldStrength();
        assertTrue(damagedShield < tank.getMaxShieldStrength());

        // When: Robot repairs itself
        RepairCommand repairCommand = new RepairCommand();
        String repairResult = repairCommand.execute(world, tank);

        // Then: Robot should start repairing
        assertTrue(repairResult.contains("\"result\":\"OK\""));
        assertTrue(repairResult.contains("Repairing"));
        assertTrue(tank.isRepairing());

        // And when repair completes (simulate time passing)
        tank.setRepairing(false);
        tank.repairShield();
        assertEquals(tank.getMaxShieldStrength(), tank.getShieldStrength());
    }

    @Test
    @DisplayName("Epic: The Arsenal - Weapon management")
    void testWeaponManagement() throws Exception {
        // Given: A robot with limited ammunition
        Robot sniper = new Robot("Marksman", RobotType.SNIPER, 0, 0);
        world.addRobot(sniper);

        assertEquals(1, sniper.getShots()); // Sniper starts with 1 shot

        // When: Robot fires its weapon
        FireCommand fireCommand = new FireCommand();
        String fireResult = fireCommand.execute(world, sniper);

        // Then: Robot should fire successfully and be out of ammo
        assertTrue(fireResult.contains("\"result\":\"OK\""));
        assertEquals(0, sniper.getShots());

        // When: Robot tries to fire again without ammo
        String secondFireResult = fireCommand.execute(world, sniper);

        // Then: Robot should not be able to fire
        assertTrue(secondFireResult.contains("No shots left") ||
                secondFireResult.contains("Cannot fire"));

        // When: Robot reloads
        ReloadCommand reloadCommand = new ReloadCommand();
        String reloadResult = reloadCommand.execute(world, sniper);

        // Then: Robot should start reloading
        assertTrue(reloadResult.contains("\"result\":\"OK\""));
        assertTrue(reloadResult.contains("Reloading"));
        assertTrue(sniper.isReloading());
    }
}
