package textformatter;

public class PlainTextFormatter implements FormatStrategy{

    @Override
    public String format(Document document){
        return document.getTitle() + "\n" + "by " + document.getAuthor()
                + "\n\n" + document.getBody();
    }

    @Override
    public String getExtension(){
        return ".txt";
    }

    @Override
    public String getName(){
        return "Plain Text";
    }
}
