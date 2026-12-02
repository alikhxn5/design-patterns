package eventlogger;

// singleton implementation. There is only ever one EventLogger and every
// app gets it through getInstance(), so logging stays consistent.
public class EventLogger {

    //only instance
    private static EventLogger instance;

    private EventLogger(){
    }

    public static EventLogger getInstance(){
        if(instance == null){
            instance = new EventLogger();
        }
        return instance;
    }

    // log a msg w/ a severity lvl (user story 2)
    public void log(LogLevel level, String message){
        System.out.println("[" + level + "] " + message);
    }

    public void debug(String message){
        log(LogLevel.DEBUG, message);
    }

    public void info(String message){
        log(LogLevel.INFO, message);
    }

    public void warning(String message){
        log(LogLevel.WARNING, message);
    }

    public void error(String message){
        log(LogLevel.ERROR, message);
    }
}
