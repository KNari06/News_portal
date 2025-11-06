package news_portal.strategies.decorators;

import news_portal.strategies.NotificationStrategy;

public abstract class NotificationDecorator implements NotificationStrategy {
    protected final NotificationStrategy wrappee;
    public NotificationDecorator(NotificationStrategy wrappee) { this.wrappee = wrappee; }
}
