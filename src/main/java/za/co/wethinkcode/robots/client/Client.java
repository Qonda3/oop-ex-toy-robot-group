package za.co.wethinkcode.robots.client;

import java.net.*;
import java.io.*;

public class Client {

    public static void main(String[] args) {
        try {
            connectToServer("localhost", SimpleClient.PORT);
        } catch (IOException e) {
            System.err.println("Connection failed: " + e.getMessage());
        }
    }

    public static void connectToServer(String host, int port) throws IOException {
        Socket socket = new Socket(host, port);
        SimpleClient client = new SimpleClient(socket);
        client.connect();
    }
}

