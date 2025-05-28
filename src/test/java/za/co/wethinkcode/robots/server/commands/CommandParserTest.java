package za.co.wethinkcode.robots.server.commands;

import org.junit.jupiter.api.Test;
import za.co.wethinkcode.robots.protocol.Request;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class CommandParserTest {

    @Test
    void testParseQuitCommand() {
        Request request = new Request("TestBot", "quit", Arrays.asList());
        Command command = CommandParser.parse(request);
        
        assertNotNull(command);
        assertTrue(command instanceof QuitCommand);
    }

    @Test
    void testParseLookCommand() {
        Request request = new Request("TestBot", "look", Arrays.asList());
        Command command = CommandParser.parse(request);
        
        assertNotNull(command);
        assertTrue(command instanceof LookCommand);
    }

    @Test
    void testParseStateCommand() {
        Request request = new Request("TestBot", "state", Arrays.asList());
        Command command = CommandParser.parse(request);
        
        assertNotNull(command);
        assertTrue(command instanceof StateCommand);
    }

    @Test
    void testParseFireCommand() {
        Request request = new Request("TestBot", "fire", Arrays.asList());
        Command command = CommandParser.parse(request);
        
        assertNotNull(command);
        assertTrue(command instanceof FireCommand);
    }

    @Test
    void testParseLaunchCommand() {
        Request request = new Request("TestBot", "launch", Arrays.asList());
        Command command = CommandParser.parse(request);
        
        assertNotNull(command);
        assertTrue(command instanceof LaunchCommand);
    }

    @Test
    void testParseForwardCommand() {
        Request request = new Request("TestBot", "forward", Arrays.asList("5"));
        Command command = CommandParser.parse(request);
        
        assertNotNull(command);
        assertTrue(command instanceof ForwardCommand);
    }

    @Test
    void testParseBackCommand() {
        Request request = new Request("TestBot", "back", Arrays.asList("3"));
        Command command = CommandParser.parse(request);
        
        assertNotNull(command);
        assertTrue(command instanceof BackCommand);
    }

    @Test
    void testParseUnknownCommand() {
        Request request = new Request("TestBot", "unknown", Arrays.asList());
        Command command = CommandParser.parse(request);
        
        assertNull(command);
    }
}
