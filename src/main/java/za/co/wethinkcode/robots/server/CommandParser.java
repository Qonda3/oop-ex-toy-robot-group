package za.co.wethinkcode.robots.server;

public class CommandParser {
    public static Command parse(String commandString) {
        String[] parts = commandString.trim().split(" ");
        String commandName = parts[0].toLowerCase();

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
                if (parts.length > 1) {
                    return new LaunchCommand(parts[1]);
                } else {
                    return null; // Invalid command
                }
            default:
                return null; // Unknown command
        }
    }

    /**
     * Parse server-only commands that should not be available to clients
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
