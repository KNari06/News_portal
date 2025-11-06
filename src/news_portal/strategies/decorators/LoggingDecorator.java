package news_portal.strategies.decorators;

import news_portal.strategies.NotificationStrategy;

public class LoggingDecorator extends NotificationDecorator {
    public LoggingDecorator(NotificationStrategy wrappee) { super(wrappee); }

    @Override
    public void send(String userName, String message) {
        System.out.println("[LOG] sending to " + userName + ": " + message);
        wrappee.send(userName, message);
    }
}
