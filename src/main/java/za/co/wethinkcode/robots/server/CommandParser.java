package za.co.wethinkcode.robots.server;

public class CommandParser {
    public static Command parse(String commandString){
        String[] parts = commandString.trim().split(" ");
        String commandName = parts[0].toLowerCase();

        switch (commandName) {
            case "quit":
                return new QuitCommand();
            case "dump":
                return new DumpCommand();
            default:
                return null;
        }
    }
}
