package za.co.wethinkcode.robots.server;

import com.fasterxml.jackson.databind.ObjectMapper;
import za.co.wethinkcode.robots.protocol.Request;
import za.co.wethinkcode.robots.protocol.Response;
import za.co.wethinkcode.robots.server.commands.Command;
import za.co.wethinkcode.robots.server.commands.CommandParser;
import za.co.wethinkcode.robots.server.commands.LaunchCommand;
import za.co.wethinkcode.robots.server.commands.QuitCommand;
import za.co.wethinkcode.robots.server.robots.Robot;
import za.co.wethinkcode.robots.server.world.World;

import java.io.*;
import java.net.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Handles individual client connections to the robot server.
 * Each client gets their own server instance running in a separate thread.
 */
public class SimpleServer implements Runnable {

    public static final int PORT = 5000;
    private final BufferedReader in;
    private final PrintWriter out;
    private final String clientMachine;
    private final World world;
    private Robot currentRobot;
    private final Socket socket;
    private final ObjectMapper objectMapper = new ObjectMapper();
    /**
     * Sets up a new server instance for a client connection.
     * Initializes input/output streams and logs the connection.
     */
    public SimpleServer(Socket socket, World world) throws IOException {
        this.world = world;
        this.socket = socket;
        clientMachine = socket.getInetAddress().getHostName();
        System.out.println("Connection from " + clientMachine);

        out = new PrintWriter(socket.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        System.out.println("Waiting for client...");
    }
    /**
     * Main server loop that handles client requests.
     * Sends welcome message, processes commands, and manages robot state.
     */
    public void run() {
        try {
            String messageFromClient;
            boolean running = true;

            // Send a welcome message in JSON format
            Map<String, Object> welcomeData = new HashMap<>();
            welcomeData.put("message", "Welcome to Robot World! Send a launch command to start.");
            Response welcomeResponse = new Response("OK", welcomeData);
            out.println(welcomeResponse.toJson());

            while (running && !socket.isClosed() && (messageFromClient = in.readLine()) != null) {
                System.out.println("Message \"" + messageFromClient + "\" from " + clientMachine);
                System.out.print(">> ");

                try {
                    // Parse the JSON request
                    Request request = Request.fromJson(messageFromClient);


                    Command command = CommandParser.parse(request);

                    if (command == null) {
                        // Send unsupported command error
                        Response errorResponse = Response.createErrorResponse("Unsupported command");
                        out.println(errorResponse.toJson());
                        continue;
                    }

                    // Handle launch command specially
                    if (command instanceof LaunchCommand) {
                        String result = command.execute(world, null);
                        out.println(result);

                        // If launch was successful, get the robot
                        if (result.contains("\"result\":\"OK\"")) {
                            currentRobot = world.getRobot(request.getRobot());
                        }
                        continue;
                    }

                    // Check if robot is launched
                    if (currentRobot == null) {
                        Response errorResponse = Response.createErrorResponse("You need to launch a robot first");
                        out.println(errorResponse.toJson());
                        continue;
                    }

                    // Execute command
                    String result = command.execute(world, currentRobot);
                    out.println(result);


                    if (command instanceof QuitCommand) {
                        running = false;
                    }
                } catch (Exception e) {
                    // Send parse error
                    try {
                        Response errorResponse = Response.createErrorResponse("Could not parse arguments");
                        out.println(errorResponse.toJson());
                    } catch (Exception ex) {
                        out.println("{\"result\":\"ERROR\",\"data\":{\"message\":\"Internal server error\"}}");
                    }
                }
            }
        } catch (IOException ex) {
            System.out.println("Shutting down single client server");
        } finally {
            closeQuietly();
        }
    }
    /**
     * Safely closes all connection resources without throwing exceptions.
     * Called when the client disconnects or an error occurs.
     */

    private void closeQuietly() {
        try {
            in.close();
            out.close();
            if (!socket.isClosed()) {
                socket.close();
            }
        } catch (IOException ex) {
            System.err.println("Error closing client connection: " + ex.getMessage());
        }
    }
}