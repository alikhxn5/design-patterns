package notifications;

// plain undecorated notifier
public class BasicNotifier implements Notifier{

    @Override
    public void send(String message){
        System.out.println("[Basic] " + message);
    }
    @Override
    public String getChannels(){
        return "Basic";
    }
}
