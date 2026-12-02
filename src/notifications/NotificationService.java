package notifications;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.Set;

public class NotificationService {

    private final Set<Channel> enabledChannels = EnumSet.noneOf(Channel.class);

    public void setPreferences(Channel... channels){
        enabledChannels.clear();
        enabledChannels.addAll(Arrays.asList(channels));
    }

    public void enable(Channel channel){
        enabledChannels.add(channel);
    }

    public void disable(Channel channel){
        enabledChannels.remove(channel);
    }

    public void sendNotification(String message){
        Notifier notifier = buildNotifier();
        notifier.send(message);
    }

    private Notifier buildNotifier(){
        Notifier notifier = new BasicNotifier();

        for(Channel channel : enabledChannels){
            switch (channel) {
                case SMS:
                    notifier = new SmsDecorator(notifier);
                    break;
                case EMAIL:
                    notifier = new EmailDecorator(notifier);
                    break;
                case SLACK:
                    notifier = new SlackDecorator(notifier);
                    break;
            }
        }
        return notifier;
    }
}
