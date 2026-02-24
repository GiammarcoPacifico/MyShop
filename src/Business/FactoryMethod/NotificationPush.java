package Business.FactoryMethod;

public class NotificationPush extends Notification {
    @Override
    public boolean sendNotification() {
        System.out.printf("Sent by push notification");
        return true;
    }
}
