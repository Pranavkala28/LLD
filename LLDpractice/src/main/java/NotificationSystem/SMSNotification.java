package NotificationSystem;

public class SMSNotification implements Notification{

    @Override
    public void send(User user, String message) {
        System.out.println("Sending message"+message+"to"+user.getPhone());
    }
}
