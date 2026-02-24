package Business.FactoryMethod;

public class NotificationEmail extends Notification {
    @Override
    public boolean sendNotification() {
        System.out.printf("Sent by email");
        return true;
    }
}
