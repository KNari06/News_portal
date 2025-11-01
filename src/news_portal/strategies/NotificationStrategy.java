package news_portal.strategies;

public interface NotificationStrategy {
    void send(String user, String message);
}
