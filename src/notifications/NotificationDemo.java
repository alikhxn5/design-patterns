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
    }
}
