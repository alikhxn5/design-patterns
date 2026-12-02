package notifications;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.Set;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final Set<Channel> enabledChannels = EnumSet.noneOf(Channel.class);
    private final List<String> history = new ArrayList<>();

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

    // build notifier, record history, send message (user story 9)
    public void sendNotification(String message){
        Notifier notifier = buildNotifier();
        notifier.send(message);

        String timestamp = LocalDateTime.now().format(TIME);
        history.add(timestamp + " | " + notifier.getChannels() + " | " + message);
    }
    public List<String> getHistory(){
        return new ArrayList<>(history);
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
                case WHATSAPP:
                    notifier = new WhatsAppDecorator(notifier);
                    break;
            }
        }
        return notifier;
    }
}
