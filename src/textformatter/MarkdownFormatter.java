package textformatter;

// user story 3, Markdown w simple formatting
public class MarkdownFormatter implements FormatStrategy {

    @Override
    public String format(Document document) {
        return "**" + document.getTitle() + "**\n"
                + "*by " + document.getAuthor() + "*\n\n"
                + document.getBody();
    }

    @Override
    public String getExtension(){
        return ".md";
    }

    @Override
    public String getName(){
        return "Markdown";
    }
}
