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
}
