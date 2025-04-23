package za.co.wethinkcode.robots.client;

import java.net.*;
import java.io.*;

public class SimpleClient {
    public static final int PORT = 5000;
    private final BufferedReader in, userInput;
    private final PrintStream out;

    public SimpleClient(Socket socket) throws IOException{
        socket = new Socket("localhost", PORT);
        out = new PrintStream(socket.getOutputStream());
        in = new BufferedReader(new InputStreamReader(
                socket.getInputStream()));
        userInput = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Connected to server. Type 'quit' to exit.");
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
                System.out.println("Response: "+messageFromServer);

                if (inputLine.equalsIgnoreCase("quit")){
                    running = false;
                }

            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
