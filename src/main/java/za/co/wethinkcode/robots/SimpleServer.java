package za.co.wethinkcode.robots;

import za.co.wethinkcode.robots.server.*;

import java.io.*;
import java.net.*;

public class SimpleServer implements Runnable {

    public static final int PORT = 5000;
    private final BufferedReader in;
    private final PrintStream out;
    private final String clientMachine;
    private final World world;
    private Robot currentRobot;
    private final Socket socket;

    public SimpleServer(Socket socket, World world) throws IOException {
        this.world = world;
        this.socket = socket;
        clientMachine = socket.getInetAddress().getHostName();
        System.out.println("Connection from " + clientMachine);

        out = new PrintStream(socket.getOutputStream());
        in = new BufferedReader(new InputStreamReader(
                socket.getInputStream()));
        System.out.println("Waiting for client...");
    }

    public void run() {
        try {
            String messageFromClient;
            boolean running = true;

            // Welcome message
            out.println("Welcome to Robot World! Type 'launch NAME' to launch a robot.");

            while(running && !socket.isClosed() && (messageFromClient = in.readLine()) != null) {
                System.out.println("Message \"" + messageFromClient + "\" from " + clientMachine);
                System.out.print(">> ");

                // Parse and execute command
                Command command = CommandParser.parse(messageFromClient);

                if (command == null) {
                    out.println("Invalid command. Try again.");
                    continue;
                }

                // Handle launch command specially
                if (command instanceof LaunchCommand) {
                    String result = command.execute(world, null);
                    out.println(result);

                    // If launch was successful, get the robot
                    if (result.contains("launched successfully")) {
                        String robotName = messageFromClient.split(" ")[1];
                        currentRobot = world.getRobot(robotName);
                    }
                    continue;
                }

                // Check if robot is launched
                if (currentRobot == null) {
                    out.println("You need to launch a robot first. Use 'launch NAME'.");
                    continue;
                }

                // Execute command
                String result = command.execute(world, currentRobot);
                out.println(result);

                // Check if quit command
                if (command instanceof QuitCommand) {
                    running = false;
                }
            }
        } catch(IOException ex) {
            System.out.println("Shutting down single client server");
        } finally {
            closeQuietly();
        }
    }

    private void closeQuietly() {
        try { in.close(); out.close();
            if (!socket.isClosed()){
                socket.close();
            }
        } catch(IOException ex) {
            System.err.println("Error closing client connection: " + ex.getMessage());
        }
    }
}