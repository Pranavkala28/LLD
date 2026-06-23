package NotificationSystem;

public class PushNotification implements Notification{
    @Override
    public void send(User user, String message) {
        System.out.println("sending message "+message+"to"+user.getDeviceID());
    }
}
