package news_portal.strategies;

public class PushNotification implements NotificationStrategy {
    @Override
    public void send(String userName, String message) {
        System.out.println("[Push] to " + userName + ": " + message);
    }
}
