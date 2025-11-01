package news_portal;

import news_portal.core.*;
import news_portal.data.*;
import news_portal.factory.NewsFactory;
import news_portal.models.News;
import news_portal.strategies.*;

import java.util.*;

public class NewsApp {
    private Scanner vvod = new Scanner(System.in);
    private UserStorage userStorage = new UserStorage();
    private NewsStorage newsStorage = new NewsStorage();
    private NewsAgency newsAgency = new NewsAgency();
    private NewsFactory newsFactory = new NewsFactory();

    public void start() {
        newsStorage.initDefaultNews();
        while (true) {
            System.out.println("\n=== NEWS PORTAL ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Browse news");
            System.out.println("4. Add news (admin)");
            System.out.println("5. Show users");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            String choice = vvod.nextLine();

            switch (choice) {
                case "1" -> register();
                case "2" -> login();
                case "3" -> browseNews();
                case "4" -> addNewsAsAdmin();
                case "5" -> userStorage.showAll();
                case "0" -> {System.out.println("Goodbye!"); return;}
                default -> System.out.println("Wrong choice!");
            }
        }
    }

    private void register() {
        System.out.print("Enter name: ");
        String name = vvod.nextLine();
        if (userStorage.findUser(name) != null) {
            System.out.println("User exists");
            return;
        }
        System.out.print("Enter email: ");
        String email = vvod.nextLine();
        System.out.print("Enter age: ");
        int age = Integer.parseInt(vvod.nextLine());
        System.out.println("Choose notification: 1) Email 2) SMS 3) Push");
        String s = vvod.nextLine();
        NotificationStrategy strategy = StrategyFactory.create(s);
        UserSubscriber user = new UserSubscriber(name, email, age, strategy);
        userStorage.addUser(user);
        System.out.println("User registered!");
    }

    private void login() {
        System.out.print("Enter name: ");
        String name = vvod.nextLine();
        UserSubscriber user = userStorage.findUser(name);
        if (user == null) {
            System.out.println("User not found");
            return;
        }
        userMenu(user);
    }

    private void browseNews() {
        System.out.println("\nAll News:");
        for (News n : newsStorage.getAll()) {
            System.out.println(n.getId() + ") [" + n.getCategory() + "] " + n.getTitle());
        }
    }

    private void addNewsAsAdmin() {
        System.out.print("Enter admin key: ");
        String key = vvod.nextLine();
        if (!key.equals("admin123")) {
            System.out.println("Wrong key");
            return;
        }
        System.out.print("Enter category (SPORT/POLITICS/MAIN): ");
        String cat = vvod.nextLine();
        System.out.print("Enter title: ");
        String title = vvod.nextLine();
        System.out.print("Enter text: ");
        String text = vvod.nextLine();
        News news = newsFactory.create(cat, title, text);
        newsStorage.add(news);
        newsAgency.notifyAllUsers(news);
        System.out.println("News added and notified subscribers!");
    }

    private void userMenu(UserSubscriber user) {
        while (true) {
            System.out.println("\nUser: " + user.getName());
            System.out.println("1. View profile");
            System.out.println("2. Change notification");
            System.out.println("3. Subscribe/Unsubscribe");
            System.out.println("4. View news feed");
            System.out.println("5. Read article");
            System.out.println("6. Bookmark article");
            System.out.println("7. View bookmarks");
            System.out.println("8. View history");
            System.out.println("9. View notifications");
            System.out.println("0. Logout");
            System.out.print("Choice: ");
            String ch = vvod.nextLine();

            switch (ch) {
                case "1" -> showProfile(user);
                case "2" -> changeStrategy(user);
                case "3" -> toggleSubscription(user);
                case "4" -> viewFeed(user);
                case "5" -> readArticle(user);
                case "6" -> bookmark(user);
                case "7" -> user.showBookmarks();
                case "8" -> user.showHistory();
                case "9" -> user.showNotifications();
                case "0" -> {return;}
                default -> System.out.println("Wrong choice!");
            }
        }
    }

    private void showProfile(UserSubscriber u) {
        System.out.println("Name: " + u.getName());
        System.out.println("Email: " + u.getEmail());
        System.out.println("Age: " + u.getAge());
        System.out.println("Subscribed: " + (u.isSubscribed() ? "Yes" : "No"));
        System.out.println("Strategy: " + u.getStrategy().getClass().getSimpleName());
    }

    private void changeStrategy(UserSubscriber u) {
        System.out.println("Choose new: 1) Email 2) SMS 3) Push");
        String s = vvod.nextLine();
        u.setStrategy(StrategyFactory.create(s));
        System.out.println("Changed!");
    }

    private void toggleSubscription(UserSubscriber u) {
        if (u.isSubscribed()) {
            newsAgency.remove(u);
            u.setSubscribed(false);
            System.out.println("You unsubscribed");
        } else {
            newsAgency.add(u);
            u.setSubscribed(true);
            System.out.println("You subscribed");
        }
    }

    private void viewFeed(UserSubscriber u) {
        System.out.println("\nYour news feed:");
        for (News n : newsStorage.getAll()) {
            System.out.println(n.getId() + ") [" + n.getCategory() + "] " + n.getTitle());
        }
    }

    private void readArticle(UserSubscriber u) {
        System.out.print("Enter article id: ");
        int id = Integer.parseInt(vvod.nextLine());
        News n = newsStorage.find(id);
        if (n == null) {
            System.out.println("No such article");
            return;
        }
        System.out.println("\n=== " + n.getTitle() + " ===\n" + n.getText());
        u.addToHistory(n);
    }

    private void bookmark(UserSubscriber u) {
        System.out.print("Enter id: ");
        int id = Integer.parseInt(vvod.nextLine());
        News n = newsStorage.find(id);
        if (n != null) {
            u.addBookmark(n);
            System.out.println("Added to bookmarks!");
        }
    }
}
