package za.co.wethinkcode.robots.server;

import java.util.ArrayList;
import java.util.List;

public class MoreObstacles {
    public static void main(String[] args) {
        list<Obstacles> obstacleList = new ArrayList<>();


        obstacleList.add(new Obstacles(5,10, 3));
        obstacleList.add(new Obstacles(15, 20, 4));
        obstacleList.add(new Obstacles(25, 30, 2));


        for (Obstacles obstacles : obstacleList) {
            System.out.println(obstacles);
        }

    }
}
