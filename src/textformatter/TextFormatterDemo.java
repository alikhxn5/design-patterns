package textformatter;

public class TextFormatterDemo {

    public static void main(String[] args){
        Document document = new Document(
                "Design Patterns",
                "Alikhan Makhamadaliev",
                "Strategy lets the editor swap formats at runtime. No if/else statement chaining needed.");

        DocumentEditor editor = new DocumentEditor(document, new PlainTextFormatter());

        // previews the document in every format
        FormatStrategy[] formats = {
                new PlainTextFormatter(),
                new HtmlFormatter(),
                new MarkdownFormatter()
        };

        for (FormatStrategy format : formats){
            editor.setFormatter(format);
            System.out.println("+-+-+" + format.getName() + "+-+-+");
            System.out.println(editor.preview());
            System.out.println();
        }

    }
}
