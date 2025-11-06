package news_portal.strategies.decorators;

import news_portal.strategies.NotificationStrategy;

public class TranslationDecorator extends NotificationDecorator {
    private final String lang;
    public TranslationDecorator(NotificationStrategy wrappee, String lang) {
        super(wrappee);
        this.lang = lang;
    }

    @Override
    public void send(String userName, String message) {
        String translated = translate(message, lang);
        wrappee.send(userName, translated);
    }

    private String translate(String msg, String lang) {
        if ("ru".equalsIgnoreCase(lang)) return "[RU] " + msg;
        return msg;
    }
}
