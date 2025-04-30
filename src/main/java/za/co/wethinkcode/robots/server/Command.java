package za.co.wethinkcode.robots.server;

    public interface Command {
        String execute(World world, Robot robot);
    }

