package NotificationSystem;

public class EmailNotification implements Notification{

    @Override
    public void send(User user, String message) {
        System.out.println("sending message "+message+"to"+user.getEmail());
    }
}
