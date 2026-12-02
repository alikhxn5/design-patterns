package notifications;

public class WhatsAppDecorator extends NotifierDecorator{

    public WhatsAppDecorator(Notifier wrapped){
        super(wrapped);
    }

    @Override
    public void send(String message){
        super.send(message);
        System.out.println("[WhatsApp] " + message);
    }

    @Override
    public String getChannels(){
        return super.getChannels() + ", WhatsApp";
    }
}
