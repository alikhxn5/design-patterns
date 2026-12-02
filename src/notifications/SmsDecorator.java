package notifications;

// add SMS on top of whatever notifier it wraps
public class SmsDecorator extends NotifierDecorator{

    public SmsDecorator(Notifier wrapped){
        super(wrapped);
    }

    @Override
    public void send(String message){
        super.send(message);
        System.out.println("[SMS] " + message);
    }
}
