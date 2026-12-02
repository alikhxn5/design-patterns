package notifications;

public class NotificationDemo {

    public static void main(String[] args){
        System.out.println("+-+ Basic Only +-+");
        Notifier basic = new BasicNotifier();
        basic.send("Free Hotdogs 12/30/27 @ 11 PM");
    }
}
