package za.co.wethinkcode.robots.server;

public class CommandParser {
    public static Command parse(String commandString) {
        String[] parts = commandString.trim().split(" ");
        String commandName = parts[0].toLowerCase();

        switch (commandName) {
            case "quit":
                return new QuitCommand();
            case "robots":
                return new RobotsCommand();
            case "dump":
                return new DumpCommand();
            case "look":
                return new LookCommand();
            case "state":
                return new StateCommand();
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
}
