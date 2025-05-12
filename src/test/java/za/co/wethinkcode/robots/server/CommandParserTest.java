package za.co.wethinkcode.robots.server;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CommandParserTest {

    @Test
    public void testParseQuitCommand() {
        Command command = CommandParser.parse("quit");
        assertNotNull(command);
        assertTrue(command instanceof QuitCommand);
    }

    @Test
    public void testParseLookCommand() {
        Command command = CommandParser.parse("look");
        assertNotNull(command);
        assertTrue(command instanceof LookCommand);
    }

    @Test
    public void testParseStateCommand() {
        Command command = CommandParser.parse("state");
        assertNotNull(command);
        assertTrue(command instanceof StateCommand);
    }

    @Test
    public void testParseLaunchCommandWithArgument() {
        Command command = CommandParser.parse("launch robot1");
        assertNotNull(command);
        assertTrue(command instanceof LaunchCommand);
    }

    @Test
    public void testParseLaunchCommandWithoutArgument() {
        Command command = CommandParser.parse("launch");
        assertNull(command);
    }

    @Test
    public void testParseUnknownCommand() {
        Command command = CommandParser.parse("unknown");
        assertNull(command);
    }

    @Test
    public void testParseServerQuitCommand() {
        Command command = CommandParser.parseServerCommand("quit");
        assertNotNull(command);
        assertTrue(command instanceof QuitCommand);
    }

    @Test
    public void testParseServerRobotsCommand() {
        Command command = CommandParser.parseServerCommand("robots");
        assertNotNull(command);
        assertTrue(command instanceof RobotsCommand);
    }

    @Test
    public void testParseServerDumpCommand() {
        Command command = CommandParser.parseServerCommand("dump");
        assertNotNull(command);
        assertTrue(command instanceof DumpCommand);
    }

    @Test
    public void testParseServerUnknownCommand() {
        Command command = CommandParser.parseServerCommand("unknown");
        assertNull(command);
    }
}
