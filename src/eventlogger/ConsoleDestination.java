package eventlogger;

// prints log entries to console (user story 4)
public class ConsoleDestination implements LogDestination{

    @Override
    public void write(String entry){
        System.out.println(entry);
    }
}
