package za.co.wethinkcode.robots.server;
import za.co.wethinkcode.flow.Recorder;


import za.co.wethinkcode.robots.server.commands.Command;
import za.co.wethinkcode.robots.server.commands.CommandParser;
import za.co.wethinkcode.robots.server.commands.QuitCommand;
import za.co.wethinkcode.robots.server.world.World;

import java.net.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Server {
    private static boolean running = true;
    private static final List<Thread> clientThreads = new ArrayList<>();

    public static void main(String[] args) throws ClassNotFoundException, IOException {
        // Create a single world instance to be shared by all clients
        World world = new World();

        ServerSocket s = new ServerSocket(SimpleServer.PORT);
        System.out.println("Server running & waiting for client connections.");
        System.out.println("Welcome to Robot World");
        System.out.println("World size: " + world.getWidth() + "x" + world.getHeight());
        System.out.println("Obstacles: " + world.getObstacles().size());
        System.out.println("Available commands:");
        System.out.println("robots - List all robots in the world\ndump - Show all world information");

        // Start a separate thread for handling server console commands
        Thread consoleThread = new Thread(() -> {
            try {
                handleServerConsole(world, s);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        consoleThread.setDaemon(true); // Make it a daemon thread so it doesn't prevent JVM shutdown
        consoleThread.start();

        try {
            while (true) {
                try {
                    Socket socket = s.accept();
                    System.out.println("\nConnection: " + socket);

                    // Create a new thread for each client
                    Runnable r = new SimpleServer(socket, world);
                    Thread task = new Thread(r);
                    clientThreads.add(task);
                    task.start();
                } catch (SocketException ex) {
                    System.out.println("Server socket closed. Exiting accept loop.");
                    break;
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        } finally {
            if (!s.isClosed()) {
                running = false;
                s.close();
            }
        }
    }

    /**
     * Handles commands entered directly on the server console.
     */
    private static void handleServerConsole(World world, ServerSocket serverSocket) throws IOException {
        BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in));
        while (running) {
            System.out.print(">> ");
            String commandString = consoleReader.readLine();

            if (commandString == null) {
                break;
            }

            Command command = CommandParser.parseServerCommand(commandString);

            if (command == null) {
                System.out.println("Unknown command. Available commands: quit, robots, dump");
                continue;
            }

            String result = command.execute(world, null);
            System.out.println(result);

            if (command instanceof QuitCommand) {
                running = false;

                try {
                    serverSocket.close();
                } catch (IOException e) {
                    System.err.println("Error closing server socket: " + e.getMessage());
                }

                synchronized (clientThreads) {
                    for (Thread thread : clientThreads) {
                        thread.interrupt();
                    }
                }

                System.out.println("Server shutting down...");
                System.exit(0);
            }
        }
    }
    // The following initialisation is REQUIRED for `flow` monitoring.
    // DO NOT REMOVE OR MODIFY THIS CODE.
    static {
        new Recorder().logRun();
    }

}
