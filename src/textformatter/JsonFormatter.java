package textformatter;

public class JsonFormatter implements FormatStrategy{

    @Override
    public String format(Document document){
        return "{\n"
                + "  \"title\": \"" + escape(document.getTitle()) + "\",\n"
                + "  \"author\": \"" + escape(document.getAuthor()) + "\",\n"
                + "  \"body\": \"" + escape(document.getBody()) + "\"\n"
                + "}";

    }

    // bc JSON strings cannot contain raw backslashes, quotes, or line breaks
    // they get escaped (escape gives a JSON string that one can paste as a value)
    // https://www.freeformatter.com/json-escape.html
    private String escape(String text){
        return text.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n");
    }

    @Override
    public String getExtension(){
        return ".json";
    }

    @Override
    public String getName(){
        return "JSON";
    }
}
