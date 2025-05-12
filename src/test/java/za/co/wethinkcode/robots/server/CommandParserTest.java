import org.junit.jupiter.api.Test;
import za.co.wethinkcode.robots.server.*;

import static org.junit.jupiter.api.Assertions.*;

public class CommandParserTest {

    @Test
    public void testParseQuitCommand() {
        Command command = CommandParser.parse("quit");
        assertTrue(command instanceof QuitCommand);
    }

    @Test
    public void testParseLookCommand() {
        Command command = CommandParser.parse("look");
        assertTrue(command instanceof LookCommand);
    }

    @Test
    public void testParseStateCommand() {
        Command command = CommandParser.parse("state");
        assertTrue(command instanceof StateCommand);
    }

    @Test
    public void testParseLaunchCommandValid() {
        Command command = CommandParser.parse("launch AlphaBot");
        assertTrue(command instanceof LaunchCommand);
    }

    @Test
    public void testParseLaunchCommandInvalidNoName() {
        Command command
