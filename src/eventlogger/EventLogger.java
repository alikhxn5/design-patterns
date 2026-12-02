package eventlogger;

import java.util.ArrayList;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// singleton implementation. There is only ever one EventLogger and every
// app gets it through getInstance(), so logging stays consistent.
public class EventLogger {

    //only instance
    private static EventLogger instance;
    private final List<String> history = new ArrayList<>();
    private final List<LogDestination> destinations = new ArrayList<>();
    private static final DateTimeFormatter FILE_TIME = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss-SSS");
    private static final DateTimeFormatter ENTRY_TIME = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private EventLogger(){
        destinations.add(new ConsoleDestination());
    }

    public static EventLogger getInstance(){
        if(instance == null){
            instance = new EventLogger();
        }
        return instance;
    }

    // log a msg w/ a severity lvl + keep history + send to every destination (user story 2 + 3 + 4)
    public void log(LogLevel level, String message) {
        String entry = formatEntry(level, message);
        history.add(entry);

        for(LogDestination destination : destinations){
            destination.write(entry);
        }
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

    // returns a copy, no accidental changes to real history by callers
    public List<String> getHistory(){
        return new ArrayList<>(history);
    }


    public List<String> getHistory(LogLevel level){
        List<String> filtered = new ArrayList<>();
        for(String entry: history){
            if(entry.startsWith("[" + level + "]")){
                filtered.add(entry);
            }
        }
        return filtered;
    }

    public void addDestination(LogDestination destination){
        destinations.add(destination);
    }

    public String archive() throws IOException{
        String fileName= "archive-" + LocalDateTime.now().format(FILE_TIME) + ".log";

        try(FileWriter writer = new FileWriter(fileName)){
            for(String entry: history){
                writer.write(entry + System.lineSeparator());
            }
        }
        history.clear();
        return fileName;
    }

    public void removeDestination(LogDestination destination){
        destinations.remove(destination);
    }

    public void clearDestinations(){
        destinations.clear();
    }

    private String formatEntry(LogLevel level, String message){
        String timestamp = LocalDateTime.now().format(ENTRY_TIME);
        return "[" + level + "] [" + timestamp + "] [" + message;
    }
}
