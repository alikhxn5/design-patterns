package eventlogger;
import java.io.FileWriter;
import java.io.IOException;

// appends log entries to a file so they're kept on program end
public class FileDestination implements LogDestination{
    private final String fileName;

    public FileDestination(String fileName){
        this.fileName = fileName;
    }

    @Override
    public void write(String entry){
        try(FileWriter writer = new FileWriter(fileName, true)){
            writer.write(entry + System.lineSeparator());
        } catch(IOException e) {
            System.err.println("Couldn't write to " + fileName + ": " + e.getMessage());
        }
    }
}
