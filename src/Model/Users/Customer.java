package Model.Users;


import Business.FactoryMethod.NotificationFactory;

public class Customer extends User {
    public enum Status { OK, BLOCKED, REMOVED }

    private NotificationFactory.NotificationType favoriteChannel;

    private Status status;

    public Customer(int id, NotificationFactory.NotificationType favoriteChannel, Status status) {
        super(id);
        this.favoriteChannel = favoriteChannel;
        this.status = status;
    }

    public Customer(int id, String email, String username, String password, NotificationFactory.NotificationType favoriteChannel, Status status) {
        super(id, email, username, password);
        this.favoriteChannel = favoriteChannel;
        this.status = status;
    }

    public Customer() {
        super();
        favoriteChannel = NotificationFactory.NotificationType.EMAIL;
        status = Status.OK;
    }



    public NotificationFactory.NotificationType getFavoriteChannel() {
        return favoriteChannel;
    }

    public void setFavoriteChannel(NotificationFactory.NotificationType favoriteChannel) {
        this.favoriteChannel = favoriteChannel;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return super.toString() + " " + status;
    }
}
