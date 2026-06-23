package NotificationSystem;

public class NotificationSystemDemo {
    public static void main(String[] args){
        NotificationService notificationService = new NotificationService();

        User user = new User("pranav@email.com", "9876543210", "deviceToken123");
        notificationService.sendNotification(NotificationType.EMAIL,user,"welcome to email");
        notificationService.sendNotification(NotificationType.SMS,user,"welcome to phone");
    }
}
