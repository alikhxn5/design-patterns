package textformatter;

// User story 2: Structured HTML
public class HtmlFormatter implements FormatStrategy{

    @Override
    public String format(Document document){
        // turn normal break lines into <br> tags
        String body = document.getBody().replace("\n", "<br>\n");

        return "<html>\n"
                + "<body>\n"
                + "<h1>" + document.getTitle() + "</h1>\n"
                + "<p><i>by " + document.getAuthor() + "</i></p>\n"
                + "<p>" + body + "</p>\n"
                + "</body>\n"
                + "</html>";
    }

    @Override
    public String getExtension(){
        return ".html";
    }

    @Override
    public String getName(){
        return "HTML";
    }

}
