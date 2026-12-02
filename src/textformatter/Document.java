package textformatter;

public class Document {
    private final String title;
    private final String author;
    private final String body;

    public Document(String title, String author, String body){
        this.title = title;
        this.author = author;
        this.body = body;
    }

    public String getTitle(){
        return title;
    }

    public String getAuthor(){
        return author;
    }

    public String getBody(){
        return body;
    }
}
