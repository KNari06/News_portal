package news_portal.strategies;

public class SMSNotification implements NotificationStrategy {
    @Override
    public void send(String user, String message) {
        System.out.println("[SMS to " + user + "] " + message);
    }
}
