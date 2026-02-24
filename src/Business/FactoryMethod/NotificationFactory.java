package Business.FactoryMethod;

public class NotificationFactory {

    public enum NotificationType { EMAIL, SMS, PUSH }

    public Notification getNotificationChannel(NotificationType type) {
        if (type == null) type = NotificationType.EMAIL; //valore di notifica
        switch (type) {
            case EMAIL: return new NotificationEmail();
            case SMS: return new NotificationSMS();
            case PUSH: return new NotificationPush();
        }
        return null;
    }
}
