package notifications;

// user story 4, adding Slack
public class SlackDecorator extends NotifierDecorator{

    public SlackDecorator(Notifier wrapped){
        super(wrapped);
    }
    @Override
    public void send(String message){
        super.send(message);
        System.out.println("[Slack] " + message);
    }

    @Override
    public String getChannels(){
        return super.getChannels() + ", SLACK";
    }

}
