package textformatter;

public class TextFormatterDemo {

    public static void main(String[] args){
        Document document = new Document(
                "Design Patterns",
                "Alikhan Makhamadaliev",
                "Strategy lets the editor swap formats at runtime. No if/else statement chaining needed.");

        DocumentEditor editor = new DocumentEditor(document, new PlainTextFormatter());
        System.out.println(editor.preview());

    }
}
