package za.co.wethinkcode.robots.client;

import java.net.*;
import java.io.*;

public class Client {

    public static void main(String[] args) throws ClassNotFoundException, IOException{

        try{
            Socket socket = new Socket("localhost", SimpleClient.PORT);
            SimpleClient client = new SimpleClient(socket);
            client.connect();
        } catch(IOException e){
            System.err.println("Connection failed: " + e.getMessage());
        }

    }
}
