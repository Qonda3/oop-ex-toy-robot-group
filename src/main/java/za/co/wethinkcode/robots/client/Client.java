package za.co.wethinkcode.robots.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import za.co.wethinkcode.robots.protocol.Request;
import za.co.wethinkcode.robots.protocol.Response;

import java.net.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
 * Client for connecting to and controlling robots in the game world.
 * Handles user input and communicates with the robot server via JSON messages.
 */
public class Client {

    public static final int PORT = 5000;
    private final BufferedReader in;
    private final PrintWriter out;
    private final Scanner scanner;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private String robotName;

    public Client(Socket socket) throws IOException {
        out = new PrintWriter(socket.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        scanner = new Scanner(System.in);

        // Read and display welcome message in JSON format
        String welcomeJson = in.readLine();
        displayResponse(welcomeJson);

        // Display available commands
        System.out.println("\nAvailable commands:");
        System.out.println("  launch NAME TYPE - Launch a robot with name and type (SNIPER, TANK, SCOUT)");
        System.out.println("  look - See what's around your robot");
        System.out.println("  state - Get the current state of your robot");
        System.out.println("  forward STEPS - Move forward by STEPS steps");
        System.out.println("  back STEPS - Move backward by STEPS steps");
        System.out.println("  turn left|right - Turn in the specified direction");
        System.out.println("  fire - Fire the robot's weapon");
        System.out.println("  repair - Repair the robot's shields");
        System.out.println("  reload - Reload the robot's weapon");
        System.out.println("  quit - Exit the program");
        System.out.println("\nRobot Types:");
        System.out.println("  SNIPER - Long range (5), few shots (1), low shield (3), high vision (8)");
        System.out.println("  TANK   - Short range (2), many shots (5), high shield (8), low vision (5)");
        System.out.println("  SCOUT  - Balanced stats, high vision (12)");
    }

    public void connect() {
        try {
            String inputLine;
            boolean running = true;
            while (running) {
                System.out.print("> ");
                inputLine = scanner.nextLine();

                // Parse the command
                String[] parts = inputLine.trim().split("\\s+");
                String command = parts[0].toLowerCase();

                // Handle quit command locally
                if (command.equals("quit")) {
                    sendRequest(createRequest("quit", new ArrayList<>()));
                    String response = in.readLine();
                    displayResponse(response);
                    running = false;
                    continue;
                }

                // Handle launch command with robot type
                if (command.equals("launch") && parts.length >= 2) {
                    robotName = parts[1];
                    List<Object> args = new ArrayList<>();
                    if (parts.length >= 3) {
                        args.add(parts[2].toUpperCase()); // Robot type
                    } else {
                        args.add("SCOUT"); // Default to scout
                    }
                    sendRequest(createRequest(command, args));
                }
                // Handle turn command
                else if (command.equals("turn") && parts.length > 1) {
                    List<Object> args = new ArrayList<>();
                    args.add(parts[1]); // left or right
                    sendRequest(createRequest(command, args));
                }
                // Handle movement commands
                else if ((command.equals("forward") || command.equals("back")) && parts.length > 1) {
                    List<Object> args = new ArrayList<>();
                    try {
                        args.add(Integer.parseInt(parts[1])); // steps
                        sendRequest(createRequest(command, args));
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number of steps: " + parts[1]);
                    }
                }
                // Handle other commands
                else {
                    sendRequest(createRequest(command, new ArrayList<>()));
                }

                // Read and display the response
                String messageFromServer = in.readLine();
                displayResponse(messageFromServer);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    /**
     * Creates a request object with the robot name, command, and arguments.
     */
    private Request createRequest(String command, List<Object> args) {
        return new Request(robotName, command, args);
    }

    private void sendRequest(Request request) throws IOException {
        try {
            String jsonRequest = request.toJson();
            out.println(jsonRequest);
            out.flush();
        } catch (Exception e) {
            System.err.println("Error sending request: " + e.getMessage());
        }
    }
    /**
     * Parses and displays the server response in a readable format.
     * Shows result, data, and state information if available.
     */
    private void displayResponse(String jsonResponse) {
        try {
            Response response = Response.fromJson(jsonResponse);

            System.out.println("Result: " + response.getResult());

            if (response.getData() != null) {
                System.out.println("Data:");
                for (String key : response.getData().keySet()) {
                    System.out.println("  " + key + ": " + response.getData().get(key));
                }
            }

            if (response.getState() != null) {
                System.out.println("State:");
                for (String key : response.getState().keySet()) {
                    System.out.println("  " + key + ": " + response.getState().get(key));
                }
            }
        } catch (Exception e) {
            System.out.println("Server: " + jsonResponse);
        }
    }
    /**
     * Entry point - connects to the robot server and starts the client.
     */
    public static void main(String[] args) throws ClassNotFoundException, IOException {
        try {
            Socket socket = new Socket("10.200.109.142", PORT);
            Client client = new Client(socket);
            client.connect();
        } catch (IOException e) {
            System.err.println("Connection failed: " + e.getMessage());
        }
    }
}