package NotificationSystem;

public class NotificationService {
    private NotificationFactory factory;

    public NotificationService() {
        this.factory = new NotificationFactory();
    }

    public void sendNotification(NotificationType notificationType, User user, String message){
        Notification notification = factory.createNotification(notificationType);
        notification.send(user,message);
    }
}
