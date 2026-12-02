package textformatter;

public interface FormatStrategy {
    String format(Document document);

    String getExtension();

    String getName();
}
