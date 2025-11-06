package news_portal.strategies;

public class StrategyFactory {
    public static NotificationStrategy create(String код) {
        switch ((код == null) ? "" : код) {
            case "2": return new SMSNotification();
            case "3": return new PushNotification();
            default: return new EmailNotification();
        }
    }
}
