package news_portal.core;

import news_portal.models.News;
import news_portal.strategies.NotificationStrategy;

import java.util.ArrayList;
import java.util.List;

public class UserSubscriber implements Subscriber {
    private String name;
    private String email;
    private int age;
    private boolean subscribed;
    private NotificationStrategy strategy;
    private List<News> bookmarks = new ArrayList<>();
    private List<News> history = new ArrayList<>();
    private List<String> notifications = new ArrayList<>();

    public UserSubscriber(String name, String email, int age, NotificationStrategy strategy) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.strategy = strategy;
        this.subscribed = false;
    }

    @Override
    public void update(News news) {
        if (subscribed) {
            String msg = "Новость: " + news.getTitle() + " (" + news.getCategory() + ")";
            strategy.send(name, msg);
            notifications.add(msg);
        }
    }

    public void addBookmark(News news) { bookmarks.add(news); }
    public void addToHistory(News news) { history.add(news); }

    public void showBookmarks() {
        System.out.println("\nBookmarks:");
        if (bookmarks.isEmpty()) System.out.println("None");
        else bookmarks.forEach(n -> System.out.println("- " + n.getTitle()));
    }

    public void showHistory() {
        System.out.println("\nHistory:");
        if (history.isEmpty()) System.out.println("Empty");
        else history.forEach(n -> System.out.println("- " + n.getTitle()));
    }

    public void showNotifications() {
        System.out.println("\nNotifications:");
        if (notifications.isEmpty()) System.out.println("None");
        else notifications.forEach(System.out::println);
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getAge() { return age; }
    public boolean isSubscribed() { return subscribed; }
    public void setSubscribed(boolean s) { subscribed = s; }
    public NotificationStrategy getStrategy() { return strategy; }
    public void setStrategy(NotificationStrategy s) { strategy = s; }
}
