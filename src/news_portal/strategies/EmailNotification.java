package news_portal.strategies;

public class EmailNotification implements NotificationStrategy {
    @Override
    public void send(String user, String message) {
        System.out.println("[Email to " + user + "] " + message);
    }
}
