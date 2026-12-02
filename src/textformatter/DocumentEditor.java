package textformatter;
import java.io.FileWriter;
import java.io.IOException;

// holds the document and the current format
public class DocumentEditor {

    private final Document document;
    private FormatStrategy formatter;

    public DocumentEditor(Document document, FormatStrategy formatter){
        this.document = document;
        this.formatter = formatter;
    }

    // previews the doc in whatever format
    public String preview(){
        return formatter.format(document);
    }

    public void setFormatter(FormatStrategy formatter){
        this.formatter = formatter;
    }

    public String save(String fileName) throws IOException{
        String fullName = fileName + formatter.getExtension();

        try(FileWriter writer = new FileWriter(fullName)){
            writer.write(preview());
        }
        return fullName;
    }
}
