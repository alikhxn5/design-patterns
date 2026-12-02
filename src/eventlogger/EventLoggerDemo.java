package eventlogger;

import jdk.jfr.Event;

public class EventLoggerDemo {

    public static void main(String[] args){

        // both vars point to the exact same object (user story1)
        EventLogger logger = EventLogger.getInstance();
        EventLogger sameLogger = EventLogger.getInstance();
        System.out.println("Is this the same instance? " + (logger == sameLogger));

        logger.info("Application started");
        logger.debug("Loading configuration");
        logger.warning("Config file not found, using default");
        logger.error("Could not connect to the database");
    }
}
