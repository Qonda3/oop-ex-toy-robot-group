package za.co.wethinkcode.robots.server;

import java.io.PrintStream;

public class CommandHandler {
    private final PrintStream out;

    public CommandHandler(PrintStream out) {
        this.out = out;
    }

    public void handleCommand(String command) {
        switch (command.toLowerCase()) {
            case "quit":
                handleQuit();
                break;
            case "robots":
                handleRobots();
                break;
            case "dump":
                handleDump();
                break;
            default:
                handleDefault(command);
        }
    }

    private void handleQuit() {
        out.println("Goodbye! Server shutting down...");
        System.exit(0);
    }

    private void handleRobots() {
        out.println("Robots in world:");
        // This should be connected to your robot list in a real implementation
        out.println("- No robots available (implementation pending)");
    }

    private void handleDump() {
        out.println("World state dump:");
        out.println("- World size: 100x100");
        out.println("- Obstacles: 1 at (10,10)");
        out.println("- Robots: 0");
    }

    private void handleDefault(String command) {
        out.println("Unsupported command: " + command);
        out.println("Supported commands: quit, robots, dump");
    }
}