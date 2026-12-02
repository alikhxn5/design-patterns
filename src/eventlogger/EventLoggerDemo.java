package eventlogger;

import java.util.List;
import java.io.IOException;


public class EventLoggerDemo {

    public static void main(String[] args) throws IOException{

        // both vars point to the exact same object (user story1)
        EventLogger logger = EventLogger.getInstance();
        EventLogger sameLogger = EventLogger.getInstance();
        System.out.println("Is this the same instance? " + (logger == sameLogger));

        logger.info("Application started");
        logger.debug("Loading configuration");
        logger.warning("Config file not found, using default");
        logger.error("Could not connect to the database");

        System.out.println("\nFull history:");
        printAll(logger.getHistory());
        System.out.println("\nErrors only:");
        printAll(logger.getHistory(LogLevel.ERROR));

        System.out.println();
        logger.addDestination(new FileDestination("app.log"));
        logger.info("This entry goes to the console along with app.log");

        String archiveFile = logger.archive();
        System.out.println("\nArchived to " + archiveFile
        + ". History now has " + logger.getHistory().size() + " entries.");

        // change destinations while the program is running (user story 8)
        System.out.println();
        ConsoleDestination console = new ConsoleDestination();
        logger.clearDestinations();
        logger.addDestination(console);
        logger.info("Only the console is active now");
        logger.removeDestination(console);
        logger.addDestination(new FileDestination("app.log"));
        logger.info("Only app.log is active now, so this won't print here");

        logger.addDestination(console);
        logger.addDestination(new RemoteDestination("https://logs.example.com"));
        logger.error("Payment service timed out");
    }

    private static void printAll(List<String> entries){
        for(String entry : entries){
            System.out.println(entry);
        }
    }
}
