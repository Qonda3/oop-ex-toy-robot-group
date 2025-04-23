package za.co.wethinkcode.robots.client;

import java.net.*;
import java.io.*;

public class SimpleClient {
    public static final int PORT = 5000;
    private final BufferedReader in;
    private final PrintStream out;

    public SimpleClient(Socket socket) throws IOException{
        socket = new Socket("localhost", PORT);
        out = new PrintStream(socket.getOutputStream());
        in = new BufferedReader(new InputStreamReader(
                socket.getInputStream()));
    }

    public void connect(){
        try {
            out.println("Hello WeThinkCode");
            out.flush();
            String messageFromServer = in.readLine();
            System.out.println("Response: "+messageFromServer);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
