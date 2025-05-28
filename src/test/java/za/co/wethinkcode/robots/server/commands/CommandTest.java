package za.co.wethinkcode.robots.server.commands;

import org.junit.jupiter.api.Test;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.world.World;

import static org.junit.jupiter.api.Assertions.*;

class CommandTest {

    @Test
    void testCommandInterface() {
        // Test that Command is an interface
        assertTrue(Command.class.isInterface());
    }

    @Test
    void testCommandHasExecuteMethod() {
        // Verify that Command interface has the execute method
        assertDoesNotThrow(() -> {
            Command.class.getDeclaredMethod("execute", World.class, Robot.class);
        });
    }

    @Test
    void testCommandImplementations() {
        // Test that all command classes implement Command interface
        assertTrue(Command.class.isAssignableFrom(QuitCommand.class));
        assertTrue(Command.class.isAssignableFrom(LookCommand.class));
        assertTrue(Command.class.isAssignableFrom(StateCommand.class));
        assertTrue(Command.class.isAssignableFrom(FireCommand.class));
        assertTrue(Command.class.isAssignableFrom(LaunchCommand.class));
        assertTrue(Command.class.isAssignableFrom(ForwardCommand.class));
        assertTrue(Command.class.isAssignableFrom(BackCommand.class));
        assertTrue(Command.class.isAssignableFrom(TurnCommand.class));
        assertTrue(Command.class.isAssignableFrom(LeftCommand.class));
        assertTrue(Command.class.isAssignableFrom(RightCommand.class));
        assertTrue(Command.class.isAssignableFrom(RepairCommand.class));
        assertTrue(Command.class.isAssignableFrom(ReloadCommand.class));
        assertTrue(Command.class.isAssignableFrom(RobotsCommand.class));
        assertTrue(Command.class.isAssignableFrom(DumpCommand.class));
    }
}
