package eventlogger;

// interface for anywhere a log entry can be written
// EventLogger only talks to this interface.
public interface LogDestination {
    void write(String entry);
}
