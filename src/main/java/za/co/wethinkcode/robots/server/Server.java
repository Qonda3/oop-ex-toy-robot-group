package za.co.wethinkcode.robots.server;

import za.co.wethinkcode.flow.Recorder;
import java.net.*;
import java.io.*;

public class Server {

    public static void main(String[] args) throws ClassNotFoundException, IOException{
        // Create a single world instance to be shared by all clients
        World world = new World();

        ServerSocket s = new ServerSocket(SimpleServer.PORT);
        System.out.println("Server running & waiting for client connections.");
        System.out.println("Welcome to Robot World");
        System.out.println("World size: " + world.getWidth() + "x" + world.getHeight());
        System.out.println("Obstacles: " + world.getObstacles().size());

        while(true){
            try {
                Socket socket = s.accept();
                System.out.println("Connection: " + socket);

                Runnable r = new SimpleServer(socket, world);
                Thread task = new Thread(r);
                task.start();
            }catch(IOException ex){
                ex.printStackTrace();
            }
        }
    }

    // The following initialisation is REQUIRED for `flow` monitoring.
    // DO NOT REMOVE OR MODIFY THIS CODE.
    static {
        new Recorder().logRun();
    }
}

