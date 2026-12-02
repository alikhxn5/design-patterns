package notifications;

public abstract class NotifierDecorator implements Notifier{

    protected final Notifier wrapped;

    public NotifierDecorator(Notifier wrapped){
        this.wrapped = wrapped;
    }

    @Override
    public void send(String message){
        wrapped.send(message);
    }

    @Override
    public String getChannels(){
        return wrapped.getChannels();
    }
}
