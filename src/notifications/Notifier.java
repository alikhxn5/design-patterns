package notifications;

// the component interface in the Decorator Pattern
public interface Notifier {
    void send(String message);

    // user story 9
    String getChannels();
}
