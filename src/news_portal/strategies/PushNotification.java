package news_portal.strategies;

public class PushNotification implements NotificationStrategy {
    @Override
    public void send(String user, String message) {
        System.out.println("[Push to " + user + "] " + message);
    }
}
