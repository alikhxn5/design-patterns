package notifications;

public class EmailDecorator extends NotifierDecorator{

    public EmailDecorator(Notifier wrapped){
        super(wrapped);
    }

    @Override
    public void send(String message){
        super.send(message);
        System.out.println("[EMAIL] " + message);
    }

    @Override
    public String getChannels() {
        return super.getChannels() + ", EMAIL";
    }
}
