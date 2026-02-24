package Business.FactoryMethod;

public class NotificationSMS extends Notification {
    @Override
    public boolean sendNotification() {
        System.out.printf("Sent by SMS");
        return true;
    }
}
