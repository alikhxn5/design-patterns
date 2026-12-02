package notifications;

public class NotificationDemo {

    public static void main(String[] args){
        System.out.println("+-+ Basic Only +-+");
        Notifier basic = new BasicNotifier();
        basic.send("Free Hotdogs 12/30/27 @ 11 PM");

        System.out.println("\n+-+ One channel at a time +-+");
        new SmsDecorator(new BasicNotifier()).send("Your login code is 12345");
        new EmailDecorator(new BasicNotifier()).send("Your monthly bills are ready");
        new SlackDecorator(new BasicNotifier()).send("Deploy finished");
        // stacking decorators for user story 7
        System.out.println("\n+-+ Stacked: SMS + Email +-+");
        Notifier stacked = new EmailDecorator(new SmsDecorator(new BasicNotifier()));
        stacked.send("Your password was changed!");
        System.out.println("Channels used: " + stacked.getChannels());

        // user story 5
        System.out.println("\n+-+ Preferences: SMS + Slack +-+");
        NotificationService service = new NotificationService();
        service.setPreferences(Channel.SMS, Channel.SLACK);
        service.sendNotification("The review on iteration #48 passed");

        // user story 10
        System.out.println("\n+-+ Slack off, Email on +-+");
        service.disable(Channel.SLACK);
        service.enable(Channel.EMAIL);
        service.sendNotification("Iteration #49 failed");

        // US6: WhatsApp was added later without changing any other channel
        System.out.println("\n+-_ WhatsApp added +-+");
        service.enable(Channel.WHATSAPP);
        service.sendNotification("Server CPU above 90%");

        // user story 9
        // see which channels were used for each alert
        System.out.println("\n+-+ Notification history +-+");
        for (String entry : service.getHistory()) {
            System.out.println(entry);
        }
    }
}
