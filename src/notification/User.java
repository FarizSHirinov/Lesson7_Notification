package notification;

public class User {

    public void sendNotification(NotificationService service, String message) {
        service.sendMessage("Salam, hörmətli müştəri! Sizin üçün məlumat var.");
    }

    public void sendNotification(NotificationService email) {
    }
}