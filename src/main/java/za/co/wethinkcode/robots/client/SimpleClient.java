package za.co.wethinkcode.robots.client;

import java.net.*;
import java.io.*;

public class SimpleClient {
    public static final int PORT = 5000;
    private final BufferedReader in, userInput;
    private final PrintStream out;

    public SimpleClient(Socket socket) throws IOException{
        out = new PrintStream(socket.getOutputStream());
        in = new BufferedReader(new InputStreamReader(
                socket.getInputStream()));
        userInput = new BufferedReader(new InputStreamReader(System.in));

        // Read and display welcome message
        String welcomeMessage = in.readLine();
        System.out.println("Server: " + welcomeMessage);
        System.out.println("Available commands:");
        System.out.println("  launch NAME - Launch a robot with the given name");
        System.out.println("  look - See what's around your robot");
        System.out.println("  state - Get the current state of your robot");
        System.out.println("  robots - List all robots in the world");
        System.out.println("  dump - Show all world information");
        System.out.println("  quit - Exit the program");
    }

    public void connect(){
        try {
            String inputLine;
            boolean running = true;
            while(running) {
                System.out.print("> ");
                inputLine = userInput.readLine();
                out.println(inputLine);
                out.flush();

                String messageFromServer = in.readLine();
                System.out.println("Server: " + messageFromServer);

                // Handle multi-line responses
                if (inputLine.equalsIgnoreCase("state") ||
                        inputLine.equalsIgnoreCase("look") ||
                        inputLine.equalsIgnoreCase("dump") ||
                        inputLine.equalsIgnoreCase("robots")) {
                    String line;
                    while ( in.ready() && (line = in.readLine()) != null) {
                        if (line.isEmpty()) break;
                        System.out.println("Server: " + line);
                    }
                }

                if (inputLine.equalsIgnoreCase("quit")){
                    running = false;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

