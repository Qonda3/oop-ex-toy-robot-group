package za.co.wethinkcode.robots.server;

public class ForwardCommand {
    public static boolean execute(Robot target, String argument) {
        int steps = Integer.parseInt(argument);
        if (target.updatePosition(steps)){
            target.setStatus("Moved forward by "+steps+" steps.");
        } else {
            target.setStatus("Sorry, I cannot go outside my safe zone.");
        }
        return true;
    }
}

