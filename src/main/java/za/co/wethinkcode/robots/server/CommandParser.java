package za.co.wethinkcode.robots.server;

import za.co.wethinkcode.robots.protocol.Request;

/**
 * Parses commands from both server console and client JSON requests.
 */
public class CommandParser {

    /**
     * Parses a JSON request into a Command object.
     *
     * @param request The JSON request to parse
     * @return The parsed Command object, or null if the command is not supported
     */
    public static Command parse(Request request) {
        String commandName = request.getCommand().toLowerCase();

        switch (commandName) {
            case "quit":
                return new QuitCommand();
            case "look":
                return new LookCommand();
            case "state":
                return new StateCommand();
            case "fire":
                return new FireCommand();
            case "launch":
                // Launch command requires at least the robot name
                return new LaunchCommand(request.getRobot());
            case "forward":
            case "back":
                // Movement commands require steps argument
                try {
                    Integer steps = request.getArgumentAsInt(0);
                    if (steps == null) {
                        return null;
                    }
                    return new MovementCommand(commandName, steps);
                } catch (NumberFormatException e) {
                    return null;
                }
            case "turn":
                // Turn command requires direction argument (left or right)
                String direction = request.getArgumentAsString(0);
                if (direction == null || (!direction.equals("left") && !direction.equals("right"))) {
                    return null;
                }
                return new TurnCommand(direction);
            case "repair":
                return new RepairCommand();
            case "reload":
                return new ReloadCommand();
            default:
                return null; // Unknown command
        }
    }

    /**
     * Parse server-only commands that should not be available to clients.
     * These are text-based commands entered in the server console.
     *
     * @param commandString The command string to parse
     * @return The parsed Command object, or null if the command is not supported
     */
    public static Command parseServerCommand(String commandString) {
        String commandName = commandString.trim().toLowerCase();

        switch (commandName) {
            case "quit":
                return new QuitCommand();
            case "robots":
                return new RobotsCommand();
            case "dump":
                return new DumpCommand();
            default:
                return null;
        }
    }
}

