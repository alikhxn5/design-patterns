package eventlogger;

// simulates sending an entry to a new destination without changing EventLogger
public class RemoteDestination implements LogDestination{

    private final String serverUrl;

    public RemoteDestination(String serverUrl){
        this.serverUrl = serverUrl;
    }

    @Override
    public void write(String entry){
        System.out.println("(sent to " + serverUrl + ") " + entry);
    }
}
