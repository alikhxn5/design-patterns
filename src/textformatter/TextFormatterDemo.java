package textformatter;
import java.io.IOException;

public class TextFormatterDemo {

    public static void main(String[] args) throws IOException{
        Document document = new Document(
                "Design Patterns",
                "Alikhan Makhamadaliev",
                "Strategy lets the editor swap formats at runtime. No if/else statement chaining needed.");

        // plain text to start
        DocumentEditor editor = new DocumentEditor(document, new PlainTextFormatter());

        // previews the document in every format
        FormatStrategy[] formats = {
                new PlainTextFormatter(),
                new HtmlFormatter(),
                new MarkdownFormatter(),
                new JsonFormatter()
        };

        for (FormatStrategy format : formats){
            editor.setFormatter(format);
            System.out.println("+-+-+" + format.getName() + "+-+-+");
            System.out.println(editor.preview());
            System.out.println();
        }

        editor.setFormatter(new HtmlFormatter());
        String savedFile = editor.save("my-document");
        System.out.println("Saved as " + savedFile);

    }
}
