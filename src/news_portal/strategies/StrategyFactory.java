package news_portal.strategies;

public class StrategyFactory {
    public static NotificationStrategy create(String choice) {
        return switch (choice) {
            case "1" -> new EmailNotification();
            case "2" -> new SMSNotification();
            case "3" -> new PushNotification();
            default -> new EmailNotification();
        };
    }
}
